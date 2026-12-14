package app.readylytics.health.core.databaseschema.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import app.readylytics.health.core.databaseschema.data.local.entity.RestingHeartRateRecordEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged

@Dao
interface RestingHeartRateRecordScanReconciliationDao {
    @Query(
        "SELECT MIN(timestampMs) AS minMs, MAX(timestampMs) AS maxMs FROM resting_heart_rate_records " +
            "WHERE timestampMs >= :startMs AND timestampMs <= :endMs " +
            "AND id NOT IN (" +
            "  SELECT sourceId FROM scan_seen_ids " +
            "  WHERE runId = :runId AND chunkId = :chunkId AND recordType = :recordType)",
    )
    suspend fun boundsOfUnstagedRows(
        startMs: Long,
        endMs: Long,
        runId: String,
        chunkId: String,
        recordType: String,
    ): StagedDeletionBounds

    @Query(
        "DELETE FROM resting_heart_rate_records " +
            "WHERE timestampMs >= :startMs AND timestampMs <= :endMs " +
            "AND id NOT IN (" +
            "  SELECT sourceId FROM scan_seen_ids " +
            "  WHERE runId = :runId AND chunkId = :chunkId AND recordType = :recordType)",
    )
    suspend fun deleteRowsNotStaged(
        startMs: Long,
        endMs: Long,
        runId: String,
        chunkId: String,
        recordType: String,
    ): Int
}

interface RestingHeartRateRecordMaintenanceDao {
    @Query(
        "SELECT * FROM resting_heart_rate_records " +
            "WHERE timestampMs >= :fromMs AND (" +
            "  timestampMs > :afterTs OR " +
            "  (timestampMs = :afterTs AND id > :afterId)" +
            ") " +
            "ORDER BY timestampMs ASC, id ASC " +
            "LIMIT :limit",
    )
    suspend fun pageAfter(
        fromMs: Long,
        afterTs: Long,
        afterId: String,
        limit: Int,
    ): List<RestingHeartRateRecordEntity>

    @Query("DELETE FROM resting_heart_rate_records WHERE timestampMs < :beforeMs")
    suspend fun deleteBeforeTimestamp(beforeMs: Long): Int

    @Query("DELETE FROM resting_heart_rate_records WHERE id = :id")
    suspend fun deleteById(id: String): Int

    @Query("SELECT * FROM resting_heart_rate_records WHERE id = :id")
    suspend fun getById(id: String): RestingHeartRateRecordEntity?

    @Query(
        "SELECT * FROM resting_heart_rate_records " +
            "WHERE id = :sourceRecordId " +
            "OR (id >= :sourceRecordId || '_' AND id < :sourceRecordId || '`') " +
            "ORDER BY timestampMs ASC",
    )
    suspend fun getBySourceRecordId(sourceRecordId: String): List<RestingHeartRateRecordEntity>

    @Query(
        "DELETE FROM resting_heart_rate_records " +
            "WHERE id = :sourceRecordId " +
            "OR (id >= :sourceRecordId || '_' AND id < :sourceRecordId || '`')",
    )
    suspend fun deleteBySourceRecordId(sourceRecordId: String): Int

    @Query("SELECT COUNT(*) FROM resting_heart_rate_records")
    suspend fun count(): Int

    @Query("DELETE FROM resting_heart_rate_records")
    suspend fun deleteAll(): Int

    @Query("SELECT * FROM resting_heart_rate_records WHERE id IN (:sourceRecordIds)")
    suspend fun getBySourceRecordIds(sourceRecordIds: List<String>): List<RestingHeartRateRecordEntity>

    @Query("DELETE FROM resting_heart_rate_records WHERE id IN (:sourceRecordIds)")
    suspend fun deleteBySourceRecordIds(sourceRecordIds: List<String>): Int}

@Dao
interface RestingHeartRateRecordDao :
    RestingHeartRateRecordScanReconciliationDao,
    RestingHeartRateRecordMaintenanceDao,
    RestingHeartRateRecordPruningDao {
    @Query("SELECT * FROM resting_heart_rate_records WHERE timestampMs >= :fromMs ORDER BY timestampMs ASC")
    fun _observeSince(fromMs: Long): Flow<List<RestingHeartRateRecordEntity>>

    fun observeSince(fromMs: Long): Flow<List<RestingHeartRateRecordEntity>>
    = _observeSince(fromMs).distinctUntilChanged()

    @Query(
        "SELECT * FROM resting_heart_rate_records WHERE timestampMs >= :startMs AND timestampMs <= :endMs " +
            "ORDER BY timestampMs ASC",
    )
    fun _observeByTimeRange(
        startMs: Long,
        endMs: Long,
    ): Flow<List<RestingHeartRateRecordEntity>>

    fun observeByTimeRange(
        startMs: Long,
        endMs: Long,
    ): Flow<List<RestingHeartRateRecordEntity>> = _observeByTimeRange(startMs, endMs).distinctUntilChanged()

    @Query("SELECT * FROM resting_heart_rate_records WHERE timestampMs >= :fromMs ORDER BY timestampMs ASC")
    suspend fun getSince(fromMs: Long): List<RestingHeartRateRecordEntity>

    @Query(
        "SELECT * FROM resting_heart_rate_records WHERE timestampMs >= :startMs AND timestampMs <= :endMs " +
            "ORDER BY timestampMs ASC",
    )
    suspend fun getByTimeRange(
        startMs: Long,
        endMs: Long,
    ): List<RestingHeartRateRecordEntity>

    @Query(
        "SELECT * FROM resting_heart_rate_records " +
            "WHERE timestampMs >= :dayStartMs AND timestampMs < :dayEndMs " +
            "ORDER BY timestampMs DESC " +
            "LIMIT 1",
    )
    suspend fun getLatestByDate(
        dayStartMs: Long,
        dayEndMs: Long,
    ): RestingHeartRateRecordEntity?

    @Query("SELECT * FROM resting_heart_rate_records ORDER BY timestampMs DESC LIMIT 1")
    suspend fun getLatest(): RestingHeartRateRecordEntity?

    @Query("SELECT * FROM resting_heart_rate_records WHERE timestampMs <= :endMs ORDER BY timestampMs DESC LIMIT 1")
    suspend fun getLatestUpTo(endMs: Long): RestingHeartRateRecordEntity?

    @Upsert
    suspend fun upsertAll(records: List<RestingHeartRateRecordEntity>)
}

interface RestingHeartRateRecordPruningDao {
    @Query(
        "DELETE FROM resting_heart_rate_records " +
            "WHERE timestampMs >= :fromMs AND timestampMs < :toMs " +
            "AND (deviceName != :deviceName OR deviceName IS NULL)",
    )
    suspend fun deleteRecordsNotMatchingDevice(
        fromMs: Long,
        toMs: Long,
        deviceName: String,
    ): Int

    @Query("DELETE FROM resting_heart_rate_records WHERE timestampMs >= :startMs AND timestampMs <= :endMs")
    suspend fun deleteBetween(startMs: Long, endMs: Long): Int

    @Query("SELECT * FROM resting_heart_rate_records WHERE timestampMs < :beforeMs ORDER BY timestampMs DESC LIMIT 1")
    suspend fun getPrevious(beforeMs: Long): RestingHeartRateRecordEntity?

}
