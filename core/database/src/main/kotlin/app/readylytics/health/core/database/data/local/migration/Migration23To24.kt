package app.readylytics.health.core.database.data.local.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Additive tables for the five Health Connect types ingested from this version on: total
 * calories burned, respiratory rate, skin temperature, height, and resting heart rate records.
 * All start empty — there is nothing to backfill from existing rows, and no existing table is
 * altered, so every previously scored day and frozen baseline is untouched.
 */
object Migration23To24 : Migration(23, 24) {
    override fun migrate(db: SupportSQLiteDatabase) {
        createTotalCaloriesBurnedTable(db)
        createRespiratoryRateTable(db)
        createSkinTemperatureTable(db)
        createHeightTable(db)
        createRestingHeartRateTable(db)
    }

    private fun createTotalCaloriesBurnedTable(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `total_calories_burned_records` (
                `id` TEXT NOT NULL,
                `startTime` INTEGER NOT NULL,
                `endTime` INTEGER NOT NULL,
                `totalCalories` REAL NOT NULL,
                `deviceName` TEXT,
                PRIMARY KEY(`id`)
            )
            """.trimIndent(),
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_total_calories_burned_records_startTime` " +
                "ON `total_calories_burned_records` (`startTime`)",
        )
    }

    private fun createRespiratoryRateTable(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `respiratory_rate_records` (
                `id` TEXT NOT NULL,
                `timestampMs` INTEGER NOT NULL,
                `rate` REAL NOT NULL,
                `deviceName` TEXT,
                PRIMARY KEY(`id`)
            )
            """.trimIndent(),
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_respiratory_rate_records_timestampMs` " +
                "ON `respiratory_rate_records` (`timestampMs`)",
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_respiratory_rate_records_timestampMs_deviceName` " +
                "ON `respiratory_rate_records` (`timestampMs`, `deviceName`)",
        )
    }

    private fun createSkinTemperatureTable(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `skin_temperature_records` (
                `id` TEXT NOT NULL,
                `startTime` INTEGER NOT NULL,
                `endTime` INTEGER NOT NULL,
                `deltaFromBaseline` REAL,
                `deviceName` TEXT,
                PRIMARY KEY(`id`)
            )
            """.trimIndent(),
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_skin_temperature_records_startTime` " +
                "ON `skin_temperature_records` (`startTime`)",
        )
    }

    private fun createHeightTable(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `height_records` (
                `id` TEXT NOT NULL,
                `timestampMs` INTEGER NOT NULL,
                `heightMeters` REAL NOT NULL,
                `deviceName` TEXT,
                PRIMARY KEY(`id`)
            )
            """.trimIndent(),
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_height_records_timestampMs` " +
                "ON `height_records` (`timestampMs`)",
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_height_records_timestampMs_deviceName` " +
                "ON `height_records` (`timestampMs`, `deviceName`)",
        )
    }

    private fun createRestingHeartRateTable(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `resting_heart_rate_records` (
                `id` TEXT NOT NULL,
                `timestampMs` INTEGER NOT NULL,
                `bpm` INTEGER NOT NULL,
                `deviceName` TEXT,
                PRIMARY KEY(`id`)
            )
            """.trimIndent(),
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_resting_heart_rate_records_timestampMs` " +
                "ON `resting_heart_rate_records` (`timestampMs`)",
        )
        db.execSQL(
            "CREATE INDEX IF NOT EXISTS `index_resting_heart_rate_records_timestampMs_deviceName` " +
                "ON `resting_heart_rate_records` (`timestampMs`, `deviceName`)",
        )
    }
}
