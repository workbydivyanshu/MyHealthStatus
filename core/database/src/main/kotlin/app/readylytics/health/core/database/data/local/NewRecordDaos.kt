package app.readylytics.health.core.database.data.local

import app.readylytics.health.core.databaseschema.data.local.dao.HeightRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.RespiratoryRateRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.RestingHeartRateRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.SkinTemperatureRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.TotalCaloriesBurnedRecordDao

/** DAOs for record types added in schema v24, bundled so RetentionCleanup stays under param limits. */
data class NewRecordDaos(
    val totalCaloriesBurnedRecordDao: TotalCaloriesBurnedRecordDao,
    val respiratoryRateRecordDao: RespiratoryRateRecordDao,
    val skinTemperatureRecordDao: SkinTemperatureRecordDao,
    val heightRecordDao: HeightRecordDao,
    val restingHeartRateRecordDao: RestingHeartRateRecordDao,
)
