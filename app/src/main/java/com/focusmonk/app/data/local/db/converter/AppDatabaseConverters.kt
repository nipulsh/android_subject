package com.focusmonk.app.data.local.db.converter

import androidx.room.TypeConverter
import com.focusmonk.app.data.local.db.entity.HabitFrequency
import com.focusmonk.app.data.local.db.entity.TaskPriority
import com.focusmonk.app.data.local.db.entity.TaskStatus

/**
 * Type converters for enums stored as stable textual values in SQLite.
 */
class AppDatabaseConverters {
    @TypeConverter fun taskPriorityFromStore(value: String): TaskPriority = TaskPriority.valueOf(value)

    @TypeConverter fun taskPriorityToStore(value: TaskPriority): String = value.name

    @TypeConverter fun taskStatusFromStore(value: String): TaskStatus = TaskStatus.valueOf(value)

    @TypeConverter fun taskStatusToStore(value: TaskStatus): String = value.name

    @TypeConverter fun habitFrequencyFromStore(value: String): HabitFrequency = HabitFrequency.valueOf(value)

    @TypeConverter fun habitFrequencyToStore(value: HabitFrequency): String = value.name
}
