package app.readylytics.health.core.databaseschema.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "respiratory_rate_records",
    indices = [
        Index(value = ["timestampMs"]),
        Index(value = ["timestampMs", "deviceName"])
    ],
)
data class RespiratoryRateRecordEntity(
    @PrimaryKey val id: String,
    val timestampMs: Long,
    val rate: Float,
    val deviceName: String? = null,
)
