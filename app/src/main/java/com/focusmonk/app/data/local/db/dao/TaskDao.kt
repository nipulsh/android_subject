package com.focusmonk.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.focusmonk.app.data.local.db.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY createdAtMillis DESC")
    fun observeTasks(): Flow<List<TaskEntity>>

    /**
     * Prioritises nearer deadlines (NULLs last), then higher priority weight, then age.
     * Used by the “next best task” suggestion pipeline.
     */
    @Query(
        """
        SELECT * FROM tasks
        WHERE status IN ('PENDING', 'IN_PROGRESS')
        ORDER BY
          deadlineMillis IS NULL,
          deadlineMillis ASC,
          CASE priority
            WHEN 'HIGH' THEN 0
            WHEN 'MEDIUM' THEN 1
            ELSE 2
          END ASC,
          createdAtMillis ASC
        """,
    )
    fun observeSchedulableTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :taskId LIMIT 1")
    suspend fun getById(taskId: Long): TaskEntity?

    @Query("SELECT * FROM tasks WHERE id = :taskId LIMIT 1")
    fun observeById(taskId: Long): Flow<TaskEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: TaskEntity): Long

    @Update
    suspend fun update(entity: TaskEntity): Int

    @Delete
    suspend fun delete(entity: TaskEntity): Int

    /**
     * Active tasks whose [com.focusmonk.app.data.local.db.entity.TaskEntity.createdAtMillis]
     * falls on today's local calendar day (SQLite date math; refine when scheduling rules evolve).
     */
    @Query(
        """
        SELECT COUNT(*) FROM tasks
        WHERE status IN ('PENDING', 'IN_PROGRESS')
        AND date(createdAtMillis / 1000, 'unixepoch') = date('now','localtime')
        """,
    )
    fun observeActiveTasksCreatedTodayCount(): Flow<Int>
}
