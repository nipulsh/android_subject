package com.focusmonk.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * A focus session anchored to an optional task. Duration is persisted in millis for deterministic math.
 *
 * Completed sessions should populate [durationMillis] consistently with [startedAtMillis] / [endedAtMillis].
 */
@Entity(
    tableName = "focus_sessions",
    foreignKeys = [
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["id"],
            childColumns = ["taskId"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [
        Index(value = ["taskId"]),
        Index(value = ["startedAtMillis"]),
    ],
)
data class SessionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val taskId: Long?,
    val durationMillis: Long,
    val startedAtMillis: Long,
    val endedAtMillis: Long?,
    val completed: Boolean,
)
