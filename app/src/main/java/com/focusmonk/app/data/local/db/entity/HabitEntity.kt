package com.focusmonk.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * A habit row stores streak bookkeeping for offline-first tracking.
 *
 * @property streakCount incremented by domain/use-case logic when completions roll forward.
 */
@Entity(
    tableName = "habits",
    indices = [
        Index(value = ["name"], unique = true),
        Index(value = ["lastCompletedMillis"]),
    ],
)
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val name: String,
    val frequency: HabitFrequency,
    val streakCount: Int,
    val lastCompletedMillis: Long?,
)
