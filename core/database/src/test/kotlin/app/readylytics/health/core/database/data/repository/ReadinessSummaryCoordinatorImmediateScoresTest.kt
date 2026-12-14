package app.readylytics.health.core.database.data.repository

import app.readylytics.health.core.databaseschema.data.local.entity.SleepSessionEntity
import app.readylytics.health.core.model.domain.model.DailySummary
import app.readylytics.health.core.model.domain.model.ReadinessResult
import app.readylytics.health.core.model.domain.model.Result
import app.readylytics.health.core.model.domain.preferences.UserPreferences
import app.readylytics.health.core.model.domain.repository.ScoringHistoryRepository
import app.readylytics.health.core.scoring.domain.scoring.AssembleDailySummaryUseCase
import app.readylytics.health.core.scoring.domain.scoring.BaselineComputer
import app.readylytics.health.core.scoring.domain.scoring.BuildLoadSeriesUseCase
import app.readylytics.health.core.scoring.domain.scoring.ComputeSleepMetricsUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

class ReadinessSummaryCoordinatorImmediateScoresTest {
    private val date: LocalDate = LocalDate.of(2026, 12, 13)
    private val zoneId: ZoneId = ZoneId.of("UTC")

    private fun session() =
        SleepSessionEntity(
            id = "s1",
            startTime = 1_700_000_000_000L,
            endTime = 1_700_032_600_000L,
            durationMinutes = 542,
            efficiency = 97f,
            deepSleepMinutes = 112,
            remSleepMinutes = 127,
            lightSleepMinutes = 303,
            awakeMinutes = 12,
        )

    private fun coordinatorWithScorer(scoredSleepScore: Float?): ReadinessSummaryCoordinator {
        val historyRepository = mockk<ScoringHistoryRepository>(relaxed = true)
        coEvery { historyRepository.getSleepRmssdForSession("s1") } returns listOf(17.2f, 18.0f)
        coEvery { historyRepository.getSleepHrSamplesForSession("s1") } returns listOf(70, 72, 74)
        val scorer = mockk<ComputeSleepMetricsUseCase>(relaxed = true)
        coEvery { scorer.invoke(any()) } returns
            Result.success(
                DailySummary(
                    date = date,
                    sleepScore = scoredSleepScore,
                    readinessResult = ReadinessResult.EMPTY,
                ),
            )
        return ReadinessSummaryCoordinator(
            dataLoader = mockk<ScoringDayDataLoader>(relaxed = true),
            seriesLoader = mockk<ScoringSeriesLoader>(relaxed = true),
            scoringHistoryRepository = historyRepository,
            baselineComputer = mockk<BaselineComputer>(relaxed = true),
            buildLoadSeriesUseCase = mockk<BuildLoadSeriesUseCase>(relaxed = true),
            computeSleepMetricsUseCase = scorer,
            resolveDailyBaselinesUseCase = mockk(relaxed = true),
            assembleDailySummaryUseCase = AssembleDailySummaryUseCase(),
        )
    }

    private suspend fun ReadinessSummaryCoordinator.compute(sessionPresent: Boolean): DailySummary =
        computeUncalibratedSummary(
            base =
                ReadinessBaseInputs(
                    session = if (sessionPresent) session() else null,
                    currentSessionIds = setOf("s1"),
                    baseSummary = DailySummary(date = date),
                    avgSpo2 = null,
                    avgBodyTemp = null,
                ),
            calibHrvBaseline = 17,
            rhrBaselineValue = 70f,
            context =
                UncalibratedScoringContext(
                    targetDate = date,
                    zoneId = zoneId,
                    nextDayMidnightMs = date.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli(),
                    dailyTrimpRaw = 0f,
                    trimpEverydayHr = 0f,
                    prefetchedSessions = null,
                    prefs = UserPreferences(),
                ),
        )

    @Test
    fun `calibrating day with session persists computed sleep score`() =
        runTest {
            val summary = coordinatorWithScorer(scoredSleepScore = 83f).compute(sessionPresent = true)

            assertEquals(83f, summary.sleepScore)
            assertTrue(summary.isCalibrating)
        }

    @Test
    fun `calibrating day without session keeps sleep score null`() =
        runTest {
            val summary = coordinatorWithScorer(scoredSleepScore = 83f).compute(sessionPresent = false)

            assertNull(summary.sleepScore)
            assertTrue(summary.isCalibrating)
        }
}
