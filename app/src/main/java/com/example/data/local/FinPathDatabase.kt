package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    LessonProgressEntity::class,
    QuizAttemptEntity::class,
    SpendingEntryEntity::class,
    UnlockedBadgeEntity::class,
  ],
  version = 1,
  exportSchema = false,
)
abstract class FinPathDatabase : RoomDatabase() {
  abstract fun finPathDao(): FinPathDao

  companion object {
    @Volatile private var instance: FinPathDatabase? = null

    fun getInstance(context: Context): FinPathDatabase {
      return instance
        ?: synchronized(this) {
          instance
            ?: Room.databaseBuilder(
                context.applicationContext,
                FinPathDatabase::class.java,
                "finpath_db",
              )
              .build()
              .also { instance = it }
        }
    }
  }
}
