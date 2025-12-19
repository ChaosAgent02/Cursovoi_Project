package com.yourname.cheesebook.data.dao

import androidx.room.*
import com.yourname.cheesebook.data.entities.*

@Dao
interface MilkDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(milks: List<Milk>)

    @Query("SELECT * FROM milk ORDER BY milkName ASC")
    suspend fun getAllMilks(): List<Milk>
}

@Dao
interface CheeseTypeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(types: List<CheeseType>)

    @Query("SELECT * FROM cheese_type ORDER BY typeName ASC")
    suspend fun getAllTypes(): List<CheeseType>
}

@Dao
interface CountryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(countries: List<Country>)

    @Query("SELECT * FROM country ORDER BY countryName ASC")
    suspend fun getAllCountries(): List<Country>
}

@Dao
interface MouldDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(moulds: List<Mould>)

    @Query("SELECT * FROM mould ORDER BY mouldType ASC")
    suspend fun getAllMoulds(): List<Mould>
}
