package barrera.alejandro.nobordersabroad.feature.scholarships.mapper

import barrera.alejandro.nobordersabroad.feature.scholarships.R
import org.junit.Assert.assertEquals
import org.junit.Test

class FlagMapperTest {
    @Test
    fun empty_returnsDefault() {
        val expected = R.drawable.flag_default_ic
        val actual = emptyList<String>().toFlagRes()
        assertEquals(expected, actual)
    }

    @Test
    fun sizeGreaterThanOne_returnsDefault() {
        val expected = R.drawable.flag_default_ic
        val actual = listOf("ES", "FR").toFlagRes()
        assertEquals(expected, actual)
    }

    @Test
    fun single_trimsAndUppercases_andMapsKnownCode() {
        val expected = R.drawable.flag_gb_ic
        val actual = listOf(" gb ").toFlagRes()
        assertEquals(expected, actual)
    }
}