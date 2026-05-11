package com.focusmonk.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.focusmonk.app.data.local.db.entity.SessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {
    @Query("SELECT * FROM focus_sessions ORDER BY startedAtMillis DESC")
    fun observeSessions(): Flow<List<SessionEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(durationMillis), 0) FROM focus_sessions
        WHERE completed = 1
        AND date(startedAtMillis / 1000, 'unixepoch') = date('now','localtime')
        """,
    )
    fun observeTodayCompletedFocusMillis(): Flow<Long>

    @Query("SELECT * FROM focus_sessions WHERE id = :sessionId LIMIT 1")
    suspend fun getById(sessionId: Long): SessionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: SessionEntity): Long

    @Update
    suspend fun update(entity: SessionEntity): Int
}
