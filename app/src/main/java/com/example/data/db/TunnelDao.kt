package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TunnelDao {
    @Query("SELECT * FROM tunnels ORDER BY createdAt DESC")
    fun getAllTunnels(): Flow<List<TunnelConfigEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTunnel(tunnel: TunnelConfigEntity): Long

    @Update
    suspend fun updateTunnel(tunnel: TunnelConfigEntity)
}
