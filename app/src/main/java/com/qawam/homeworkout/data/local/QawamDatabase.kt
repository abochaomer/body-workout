package com.qawam.homeworkout.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "workout_logs")
data class WorkoutLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampMillis: Long,
    val dayEpoch: Long,
    val weekNumber: Int,
    val dayNumber: Int,
    val sessionTitleAr: String,
    val durationMinutes: Int,
    val exercisesCompleted: Int,
    val feedbackCode: String // EASY, JUST_RIGHT, HARD
)

@Entity(tableName = "body_measurements")
data class BodyMeasurementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampMillis: Long,
    val weightKg: Float?,
    val waistCm: Float?,
    val noteAr: String = ""
)

@Entity(tableName = "earned_badges")
data class BadgeEntity(
    @PrimaryKey val badgeId: String,
    val titleAr: String,
    val descriptionAr: String,
    val earnedAtMillis: Long
)

@Dao
interface QawamDao {
    @Query("SELECT * FROM workout_logs ORDER BY timestampMillis DESC")
    fun observeWorkoutLogs(): Flow<List<WorkoutLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkoutLog(log: WorkoutLogEntity)

    @Query("SELECT * FROM body_measurements ORDER BY timestampMillis DESC")
    fun observeMeasurements(): Flow<List<BodyMeasurementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeasurement(measurement: BodyMeasurementEntity)

    @Query("DELETE FROM body_measurements WHERE id = :id")
    suspend fun deleteMeasurement(id: Long)

    @Query("SELECT * FROM earned_badges ORDER BY earnedAtMillis DESC")
    fun observeBadges(): Flow<List<BadgeEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadge(badge: BadgeEntity)
}

@Database(
    entities = [
        WorkoutLogEntity::class,
        BodyMeasurementEntity::class,
        BadgeEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class QawamDatabase : RoomDatabase() {
    abstract fun dao(): QawamDao

    companion object {
        @Volatile
        private var INSTANCE: QawamDatabase? = null

        fun getInstance(context: Context): QawamDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QawamDatabase::class.java,
                    "qawam_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
