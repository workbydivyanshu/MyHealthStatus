package app.readylytics.health.core.databaseschema.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "height_records",
    indices = [
        Index(value = ["timestampMs"]),
        Index(value = ["timestampMs", "deviceName"])
    ],
)
data class HeightRecordEntity(
    @PrimaryKey val id: String,
    val timestampMs: Long,
    val heightMeters: Double,
    val deviceName: String? = null,
)
