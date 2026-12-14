package app.readylytics.health.core.ui.components.metriccard

import org.junit.Assert.assertEquals
import org.junit.Test

class UniversalMetricCardSpecTest {
    @Test
    fun specProperties_exposesSupportedModes() {
        val spec =
            UniversalMetricCardSpec(
                supportedModes = listOf(UniversalCardDisplayMode.GAUGE, UniversalCardDisplayMode.BAR),
            )

        assertEquals(listOf(UniversalCardDisplayMode.GAUGE, UniversalCardDisplayMode.BAR), spec.supportedModes)
    }

    @Test
    fun specProperties_exposesSingleSupportedMode() {
        val spec =
            UniversalMetricCardSpec(
                supportedModes = listOf(UniversalCardDisplayMode.VALUE),
            )

        assertEquals(listOf(UniversalCardDisplayMode.VALUE), spec.supportedModes)
    }
}
