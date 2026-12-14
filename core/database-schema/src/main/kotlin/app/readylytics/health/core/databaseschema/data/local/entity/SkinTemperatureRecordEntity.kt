package app.readylytics.health.core.databaseschema.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "skin_temperature_records",
    indices = [
        Index(value = ["startTime"])
    ],
)
data class SkinTemperatureRecordEntity(
    @PrimaryKey val id: String,
    val startTime: Long,
    val endTime: Long,
    val deltaFromBaseline: Float?,
    val deviceName: String? = null,
)
