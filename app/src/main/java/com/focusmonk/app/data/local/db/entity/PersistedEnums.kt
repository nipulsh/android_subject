package com.focusmonk.app.data.local.db.entity

/** Persistence enums for Room. Domain models mirror these names as the clean layer evolves. */

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH,
}

enum class TaskStatus {
    PENDING,
    IN_PROGRESS,
    DONE,
    ARCHIVED,
}

enum class HabitFrequency {
    DAILY,
    WEEKLY,
    CUSTOM,
}
