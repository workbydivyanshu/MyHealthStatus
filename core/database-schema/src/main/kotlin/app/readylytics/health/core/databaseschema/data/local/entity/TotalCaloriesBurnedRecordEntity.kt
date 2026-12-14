package app.readylytics.health.core.databaseschema.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "total_calories_burned_records",
    indices = [
        Index(value = ["startTime"])
    ],
)
data class TotalCaloriesBurnedRecordEntity(
    @PrimaryKey val id: String,
    val startTime: Long,
    val endTime: Long,
    val totalCalories: Double,
    val deviceName: String? = null,
)
