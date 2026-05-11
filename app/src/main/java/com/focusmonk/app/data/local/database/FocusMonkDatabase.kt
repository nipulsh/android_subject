package com.focusmonk.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.focusmonk.app.data.local.db.converter.AppDatabaseConverters
import com.focusmonk.app.data.local.db.dao.HabitDao
import com.focusmonk.app.data.local.db.dao.SessionDao
import com.focusmonk.app.data.local.db.dao.TaskDao
import com.focusmonk.app.data.local.db.entity.HabitEntity
import com.focusmonk.app.data.local.db.entity.SessionEntity
import com.focusmonk.app.data.local.db.entity.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        HabitEntity::class,
        SessionEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(AppDatabaseConverters::class)
abstract class FocusMonkDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    abstract fun habitDao(): HabitDao

    abstract fun sessionDao(): SessionDao

    companion object {
        const val NAME: String = "focus_monk.db"
    }
}
