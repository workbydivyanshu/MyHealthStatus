package app.readylytics.health.feature.dashboard

import app.readylytics.health.core.model.domain.dashboard.ModeSpec
import app.readylytics.health.core.ui.components.metriccard.UniversalMetricCardSpec
import app.readylytics.health.core.ui.components.metriccard.toUniversalMode

internal fun ModeSpec.toUniversalSpec(): UniversalMetricCardSpec =
    UniversalMetricCardSpec(
        supportedModes = supportedModes.map { it.toUniversalMode() },
    )
