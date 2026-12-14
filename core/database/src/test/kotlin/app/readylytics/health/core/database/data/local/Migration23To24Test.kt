package app.readylytics.health.core.database.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.test.platform.app.InstrumentationRegistry
import app.readylytics.health.core.database.data.local.migration.Migration23To24
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class Migration23To24Test {
    @get:Rule
    val helper = MigrationTestHelper(InstrumentationRegistry.getInstrumentation(), HealthDatabase::class.java)

    @Test
    fun migrationCreatesNewTablesAndPreservesExistingRows() {
        helper.createDatabase(TEST_DATABASE, 23).apply {
            execSQL(
                "INSERT INTO health_source_records " +
                    "(sourceRecordId, recordType, createdAtMs, metadataState, sourceRevision) " +
                    "VALUES ('hc-1', 'HEART_RATE', 1000, 'AUTHORITATIVE', 1)",
            )
            close()
        }

        val db = helper.runMigrationsAndValidate(TEST_DATABASE, 24, true, Migration23To24)

        db.query("SELECT COUNT(*) FROM health_source_records").use { cursor ->
            assertTrue(cursor.moveToFirst())
            assertEquals(1, cursor.getInt(0))
        }
        for (table in NEW_TABLES) {
            db.query("SELECT COUNT(*) FROM $table").use { cursor ->
                assertTrue("$table should exist and start empty", cursor.moveToFirst())
                assertEquals(0, cursor.getInt(0))
            }
        }
        db.close()
    }

    private companion object {
        const val TEST_DATABASE = "migration-23-24-test.db"
        val NEW_TABLES =
            listOf(
                "total_calories_burned_records",
                "respiratory_rate_records",
                "skin_temperature_records",
                "height_records",
                "resting_heart_rate_records",
            )
    }
}
