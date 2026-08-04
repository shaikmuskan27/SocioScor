package com.socioscor.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FeatureEntity::class], version = 1, exportSchema = false)
abstract class SocioScorDatabase : RoomDatabase() {
    abstract fun featureDao(): FeatureDao
}
