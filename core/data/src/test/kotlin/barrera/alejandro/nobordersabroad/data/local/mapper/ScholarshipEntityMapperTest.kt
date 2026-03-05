package barrera.alejandro.nobordersabroad.data.local.mapper

import barrera.alejandro.nobordersabroad.data.local.entity.TestScholarshipEntityFactory
import java.util.Locale
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class ScholarshipEntityMapperTest {

    private val previousLocale: Locale = Locale.getDefault()

    @After
    fun tearDown() {
        Locale.setDefault(previousLocale)
    }

    @Test
    fun toScholarship_parsesCountryCodes_trimsAndFiltersBlanks() {
        Locale.setDefault(Locale.forLanguageTag("es"))

        val entity = TestScholarshipEntityFactory.create(
            countryCodes = " ES, , gb ,FR,, "
        )

        val result = entity.toScholarship()

        val expected = listOf("ES", "gb", "FR")
        val actual = result.countryCodes
        assertEquals(expected, actual)
    }

    @Test
    fun toScholarship_resolvesLocalizedFields_basedOnLocaleLanguage() {
        Locale.setDefault(Locale.forLanguageTag("es"))

        val entity = TestScholarshipEntityFactory.create(
            universityEn = "Uni EN",
            universityEs = "Uni ES",
            universityRu = "Uni RU"
        )

        val result = entity.toScholarship()

        val expected = "Uni ES"
        val actual = result.university
        assertEquals(expected, actual)
    }
}