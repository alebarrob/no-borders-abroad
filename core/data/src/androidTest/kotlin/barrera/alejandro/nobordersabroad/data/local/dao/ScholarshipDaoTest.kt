package barrera.alejandro.nobordersabroad.data.local.dao

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import barrera.alejandro.nobordersabroad.data.local.database.NoBordersAbroadDatabase
import barrera.alejandro.nobordersabroad.data.local.entity.ScholarshipEntity
import barrera.alejandro.nobordersabroad.data.local.entity.TestScholarshipEntityFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate

@RunWith(AndroidJUnit4::class)
class ScholarshipDaoRoomTest {
    private lateinit var inMemoryDatabase: NoBordersAbroadDatabase
    private lateinit var dao: ScholarshipDao

    @Before
    fun setup() {
        val context: Context = ApplicationProvider.getApplicationContext()
        inMemoryDatabase = Room.inMemoryDatabaseBuilder(
            context,
            NoBordersAbroadDatabase::class.java
        ).allowMainThreadQueries()
            .build()

        dao = inMemoryDatabase.scholarshipDao()
    }

    @After
    fun tearDown() {
        inMemoryDatabase.close()
    }

    private fun entity(
        id: String,
        deadline: LocalDate,
        updatedAtMs: Long = 0L
    ): ScholarshipEntity =
        TestScholarshipEntityFactory.create(
            id = id,
            deadline = deadline,
            updatedAtMs = updatedAtMs
        )

    @Test
    fun getScholarshipsByDeadlineBetween_returnsOnlyEntitiesWithinInclusiveRange() = runTest {
        val start = LocalDate.of(2026, 3, 1)
        val end = LocalDate.of(2026, 3, 31)
        val middle = LocalDate.of(2026, 3, 15)

        val outsideBefore = entity("before", start.minusDays(1))
        val atStart = entity("start", start)
        val atMiddle = entity("middle", middle)
        val atEnd = entity("end", end)
        val outsideAfter = entity("after", end.plusDays(1))

        dao.upsertScholarships(
            listOf(outsideBefore, atStart, atMiddle, atEnd, outsideAfter)
        )

        val result =
            dao.getScholarshipsByDeadlineBetween(start.toEpochDay(), end.toEpochDay()).first()

        val expected = setOf("start", "middle", "end")
        val actual = result.map { entity -> entity.id }.toSet()

        assertEquals(expected, actual)
    }

    @Test
    fun upsertScholarships_insertsAndUpdates() = runTest {
        val d = LocalDate.of(2026, 3, 10)

        val a = entity(id = "1", deadline = d, updatedAtMs = 1000L)
        dao.upsertScholarships(listOf(a))

        val fromDb1 = dao.getScholarshipById("1").first()
        assertNotNull(fromDb1)

        val b = entity(id = "1", deadline = d, updatedAtMs = 2000L)
        dao.upsertScholarships(listOf(b))

        val fromDb2 = dao.getScholarshipById("1").first()
        assertNotNull(fromDb2)

        val expected = 2000L
        val actual = fromDb2!!.updatedAtEpochMillis

        assertEquals(expected, actual)
    }

    @Test
    fun getScholarshipById_returnsNull_whenMissing() = runTest {
        val missing = dao.getScholarshipById("missing").first()
        assertNull(missing)
    }
}