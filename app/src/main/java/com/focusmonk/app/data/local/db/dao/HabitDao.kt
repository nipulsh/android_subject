package com.focusmonk.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.focusmonk.app.data.local.db.entity.HabitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY name COLLATE NOCASE ASC")
    fun observeHabits(): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habits WHERE id = :habitId LIMIT 1")
    suspend fun getById(habitId: Long): HabitEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(entity: HabitEntity): Long

    @Update
    suspend fun update(entity: HabitEntity): Int

    @Delete
    suspend fun delete(entity: HabitEntity): Int

    @Query(
        """
        SELECT COUNT(*) FROM habits
        WHERE lastCompletedMillis IS NOT NULL
        AND date(lastCompletedMillis / 1000, 'unixepoch') = date('now','localtime')
        """,
    )
    fun observeHabitsCompletedTodayCount(): Flow<Int>
}
