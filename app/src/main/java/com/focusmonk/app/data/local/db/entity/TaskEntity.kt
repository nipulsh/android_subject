package com.focusmonk.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * A task captures deep-work items with scheduling metadata.
 *
 * @property deadlineMillis optional epoch millis deadline for sorting suggestions.
 */
@Entity(
    tableName = "tasks",
    indices = [
        Index(value = ["status"]),
        Index(value = ["priority"]),
        Index(value = ["deadlineMillis"]),
        Index(value = ["createdAtMillis"]),
    ],
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val description: String?,
    val deadlineMillis: Long?,
    val priority: TaskPriority,
    val status: TaskStatus,
    val createdAtMillis: Long,
)
