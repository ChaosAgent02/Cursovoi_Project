package com.yourname.cheesebook.di

import android.content.Context
import androidx.room.Room
import com.yourname.cheesebook.data.dao.*
import com.yourname.cheesebook.data.database.CheeseDatabase
import com.yourname.cheesebook.data.database.DatabaseInitializer
import com.yourname.cheesebook.data.repository.CheeseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): CheeseDatabase {
        return Room.databaseBuilder(
            context,
            CheeseDatabase::class.java,
            "cheese_book.db"
        ).fallbackToDestructiveMigration().build()
    }
    @Singleton
    @Provides
    fun provideCheeseDao(database: CheeseDatabase): CheeseDao {
        return database.cheeseDao()
    }

    @Singleton
    @Provides
    fun provideMilkDao(database: CheeseDatabase): MilkDao {
        return database.milkDao()
    }

    @Singleton
    @Provides
    fun provideCheeseTypeDao(database: CheeseDatabase): CheeseTypeDao {
        return database.cheeseTypeDao()
    }

    @Singleton
    @Provides
    fun provideCountryDao(database: CheeseDatabase): CountryDao {
        return database.countryDao()
    }

    @Singleton
    @Provides
    fun provideMouldDao(database: CheeseDatabase): MouldDao {
        return database.mouldDao()
    }

    @Singleton
    @Provides
    fun provideCheeseRepository(
        cheeseDao: CheeseDao,
        milkDao: MilkDao,
        typeDao: CheeseTypeDao,
        countryDao: CountryDao,
        mouldDao: MouldDao
    ): CheeseRepository {
        return CheeseRepository(
            cheeseDao,
            milkDao,
            typeDao,
            countryDao,
            mouldDao
        )
    }

    @Singleton
    @Provides
    fun provideDatabaseInitializer(
        cheeseDao: CheeseDao,
        milkDao: MilkDao,
        typeDao: CheeseTypeDao,
        countryDao: CountryDao,
        mouldDao: MouldDao
    ): DatabaseInitializer {
        return DatabaseInitializer(
            cheeseDao,
            milkDao,
            typeDao,
            countryDao,
            mouldDao
        )
    }
}


