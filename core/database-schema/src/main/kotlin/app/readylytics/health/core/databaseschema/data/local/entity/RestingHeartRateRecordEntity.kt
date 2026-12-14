package app.readylytics.health.core.databaseschema.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "resting_heart_rate_records",
    indices = [
        Index(value = ["timestampMs"]),
        Index(value = ["timestampMs", "deviceName"])
    ],
)
data class RestingHeartRateRecordEntity(
    @PrimaryKey val id: String,
    val timestampMs: Long,
    val bpm: Int,
    val deviceName: String? = null,
)
