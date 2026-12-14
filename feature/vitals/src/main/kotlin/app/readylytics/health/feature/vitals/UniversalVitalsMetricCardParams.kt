package app.readylytics.health.feature.vitals

import app.readylytics.health.core.model.domain.model.MetricStatus
import app.readylytics.health.core.ui.components.metriccard.UniversalCardDisplayMode

internal data class UniversalVitalsMetricCardParams(
    val title: String,
    val valueText: String,
    val status: MetricStatus,
    val tooltip: String,
    val rawValue: Float?,
    val maxValue: Float,
    val supportedModes: List<UniversalCardDisplayMode>,
    val requestedMode: UniversalCardDisplayMode,
    val unitText: String = "",
    val secondaryText: String? = null,
)
