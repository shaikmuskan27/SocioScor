package com.socioscor.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FeatureDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeature(feature: FeatureEntity)

    @Query("SELECT * FROM alternative_features ORDER BY timestamp DESC")
    suspend fun getAllFeatures(): List<FeatureEntity>

    @Query("DELETE FROM alternative_features")
    suspend fun purgeAllData()
}
