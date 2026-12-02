package com.maxidev.wallsplash.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.maxidev.wallsplash.data.local.dao.HistoryDao
import com.maxidev.wallsplash.data.local.entity.HistoryEntity

@Database(
    entities = [HistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class WallsplashDataBase: RoomDatabase() {

    abstract fun historyDao(): HistoryDao
}