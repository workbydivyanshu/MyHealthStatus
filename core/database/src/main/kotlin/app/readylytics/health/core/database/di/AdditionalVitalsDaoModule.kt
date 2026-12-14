package app.readylytics.health.core.database.di

import app.readylytics.health.core.database.data.local.HealthDatabase
import app.readylytics.health.core.databaseschema.data.local.dao.HeightRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.RespiratoryRateRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.RestingHeartRateRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.SkinTemperatureRecordDao
import app.readylytics.health.core.databaseschema.data.local.dao.TotalCaloriesBurnedRecordDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Providers for record types added after VitalsDaoModule reached the function-count budget. */
@Module
@InstallIn(SingletonComponent::class)
object AdditionalVitalsDaoModule {
    @Provides
    fun provideTotalCaloriesBurnedRecordDao(db: HealthDatabase): TotalCaloriesBurnedRecordDao =
        db.totalCaloriesBurnedRecordDao()

    @Provides
    fun provideRespiratoryRateRecordDao(db: HealthDatabase): RespiratoryRateRecordDao =
        db.respiratoryRateRecordDao()

    @Provides
    fun provideSkinTemperatureRecordDao(db: HealthDatabase): SkinTemperatureRecordDao =
        db.skinTemperatureRecordDao()

    @Provides
    fun provideHeightRecordDao(db: HealthDatabase): HeightRecordDao = db.heightRecordDao()

    @Provides
    fun provideRestingHeartRateRecordDao(db: HealthDatabase): RestingHeartRateRecordDao =
        db.restingHeartRateRecordDao()
}
