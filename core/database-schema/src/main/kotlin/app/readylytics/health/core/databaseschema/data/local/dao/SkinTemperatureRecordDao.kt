package app.readylytics.health.core.databaseschema.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import app.readylytics.health.core.databaseschema.data.local.entity.SkinTemperatureRecordEntity

/**
 * Staged-scan reconciliation for `skin_temperature_records`: bounds/delete of rows this run's completed scan
 * never staged, mirroring [StepRecordScanReconciliationDao].
 */
interface SkinTemperatureRecordScanReconciliationDao {
    @Query(
        "SELECT MIN(startTime) AS minMs, MAX(endTime) AS maxMs FROM skin_temperature_records " +
            "WHERE startTime >= :startMs AND endTime <= :endMs " +
            "AND id NOT IN (" +
            "  SELECT sourceId FROM scan_seen_ids " +
            "  WHERE runId = :runId AND chunkId = :chunkId AND recordType = :recordType)",
    )
    suspend fun boundsOfUnstagedRecords(
        startMs: Long,
        endMs: Long,
        runId: String,
        chunkId: String,
        recordType: String,
    ): StagedDeletionBounds

    @Query(
        "DELETE FROM skin_temperature_records " +
            "WHERE startTime >= :startMs AND endTime <= :endMs " +
            "AND id NOT IN (" +
            "  SELECT sourceId FROM scan_seen_ids " +
            "  WHERE runId = :runId AND chunkId = :chunkId AND recordType = :recordType)",
    )
    suspend fun deleteRecordsNotStaged(
        startMs: Long,
        endMs: Long,
        runId: String,
        chunkId: String,
        recordType: String,
    ): Int
    @Query(
        "DELETE FROM skin_temperature_records " +
            "WHERE startTime >= :fromMs AND startTime < :toMs " +
            "AND (deviceName != :deviceName OR deviceName IS NULL)",
    )
    suspend fun deleteRecordsNotMatchingDevice(
        fromMs: Long,
        toMs: Long,
        deviceName: String,
    ): Int
}

@Dao
interface SkinTemperatureRecordDao : SkinTemperatureRecordScanReconciliationDao {
    @Upsert
    suspend fun upsertAll(records: List<SkinTemperatureRecordEntity>)

    @Query(
        "SELECT * FROM skin_temperature_records " +
            "WHERE startTime >= :fromMs AND (" +
            "  startTime > :afterTs OR " +
            "  (startTime = :afterTs AND id > :afterId)" +
            ") " +
            "ORDER BY startTime ASC, id ASC " +
            "LIMIT :limit",
    )
    suspend fun pageAfter(
        fromMs: Long,
        afterTs: Long,
        afterId: String,
        limit: Int,
    ): List<SkinTemperatureRecordEntity>

    @Query("SELECT * FROM skin_temperature_records WHERE id = :id")
    suspend fun getById(id: String): SkinTemperatureRecordEntity?

    @Query("DELETE FROM skin_temperature_records WHERE id = :id")
    suspend fun deleteById(id: String): Int

    @Query("DELETE FROM skin_temperature_records WHERE startTime < :beforeMs")
    suspend fun deleteBeforeTimestamp(beforeMs: Long): Int

    @Query("SELECT COUNT(*) FROM skin_temperature_records")
    suspend fun count(): Int

    @Query("DELETE FROM skin_temperature_records")
    suspend fun deleteAll(): Int

    @Query(
        "SELECT * FROM skin_temperature_records WHERE startTime >= :startMs AND endTime <= :endMs " +
            "ORDER BY startTime ASC",
    )
    suspend fun getBetween(startMs: Long, endMs: Long): List<SkinTemperatureRecordEntity>

    @Query("SELECT * FROM skin_temperature_records WHERE id IN (:ids)")
    suspend fun getByIds(ids: List<String>): List<SkinTemperatureRecordEntity>

    @Query("DELETE FROM skin_temperature_records WHERE id IN (:ids)")
    suspend fun deleteByIds(ids: List<String>): Int

}
