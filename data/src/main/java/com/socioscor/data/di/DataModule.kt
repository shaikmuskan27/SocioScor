package com.socioscor.data.di

import android.content.Context
import androidx.room.Room
import com.socioscor.data.local.FeatureDao
import com.socioscor.data.local.SocioScorDatabase
import com.socioscor.data.repository.FeatureExtractorRepositoryImpl
import com.socioscor.data.repository.MockLocalScoringEngine
import com.socioscor.domain.repository.FeatureExtractorRepository
import com.socioscor.domain.repository.LocalScoringEngine
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.sqlcipher.database.SupportFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModuleBinds {

    @Binds
    @Singleton
    abstract fun bindFeatureExtractorRepository(
        impl: FeatureExtractorRepositoryImpl
    ): FeatureExtractorRepository

    @Binds
    @Singleton
    abstract fun bindLocalScoringEngine(
        impl: MockLocalScoringEngine
    ): LocalScoringEngine
}

@Module
@InstallIn(SingletonComponent::class)
object DataModuleProvides {

    @Provides
    @Singleton
    fun provideSocioScorDatabase(@ApplicationContext context: Context): SocioScorDatabase {
        // In a real production app, you would retrieve the passphrase from the Android Keystore
        val passphrase = "DummyEncryptedPassphrase".toByteArray()
        val factory = SupportFactory(passphrase)

        return Room.databaseBuilder(
            context,
            SocioScorDatabase::class.java,
            "socioscor_encrypted.db"
        )
            .openHelperFactory(factory)
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideFeatureDao(database: SocioScorDatabase): FeatureDao {
        return database.featureDao()
    }
}
