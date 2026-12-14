package app.readylytics.health.feature.vitals

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import app.readylytics.health.core.ui.components.metriccard.UniversalCardDisplayMode
import app.readylytics.health.core.ui.components.metriccard.UniversalMetricCard
import app.readylytics.health.core.ui.components.metriccard.UniversalMetricCardSpec
import app.readylytics.health.core.ui.components.metriccard.UniversalMetricPresentation
import app.readylytics.health.core.ui.components.metriccard.UniversalMetricScalePreparer

@Composable
internal fun UniversalVitalsMetricCard(
    params: UniversalVitalsMetricCardParams,
    modifier: Modifier = Modifier,
    isEditing: Boolean = false,
    onModeSelected: (UniversalCardDisplayMode) -> Unit = {},
    onClick: (() -> Unit)? = null,
) {
    UniversalMetricCard(
        presentation =
            UniversalMetricPresentation(
                title = params.title,
                valueText = params.valueText,
                unitText = params.unitText,
                secondaryText = params.secondaryText,
                status = params.status,
                tooltip = params.tooltip,
                accessibilityDescription = "${params.title}: ${params.valueText} ${params.unitText}",
                visual = UniversalMetricScalePreparer.score(params.rawValue, 0f, params.maxValue),
            ),
        specification =
            UniversalMetricCardSpec(
                supportedModes = params.supportedModes,
            ),
        requestedMode = params.requestedMode,
        isEditing = isEditing,
        onModeSelected = onModeSelected,
        modifier = modifier,
        onClick = if (isEditing) null else onClick,
    )
}
