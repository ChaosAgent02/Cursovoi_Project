package com.yourname.cheesebook.data.dao
import androidx.room.*
import com.yourname.cheesebook.data.entities.Cheese
import com.yourname.cheesebook.data.entities.CheeseWithDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface CheeseDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cheeses: List<Cheese>)

    @Query("SELECT * FROM cheese ORDER BY cheeseName ASC")
    fun getAllCheeses(): Flow<List<Cheese>>

    @Query("SELECT * FROM cheese WHERE cheeseId = :id")
    suspend fun getCheeseById(id: Int): Cheese?


    @Query("SELECT * FROM cheese WHERE LOWER(cheeseName) LIKE '%' || LOWER(:query) || '%' ORDER BY cheeseName ASC")
    fun searchCheeses(query: String): Flow<List<Cheese>>


    @Query("SELECT * FROM cheese WHERE cTypeId = :typeId ORDER BY cheeseName ASC")
    fun getCheesesByType(typeId: Int): Flow<List<Cheese>>

    @Query("SELECT * FROM cheese WHERE cMouldId = :mouldId ORDER BY cheeseName ASC")
    fun getCheesesByMould(mouldId: Int): Flow<List<Cheese>>

    @Query("SELECT * FROM cheese WHERE cMilkId = :milkId ORDER BY cheeseName ASC")
    fun getCheesesByMilk(milkId: Int): Flow<List<Cheese>>

    @Query("SELECT * FROM cheese WHERE cCountryId = :countryId ORDER BY cheeseName ASC")
    fun getCheesesByCountry(countryId: Int): Flow<List<Cheese>>

    @Query("SELECT COUNT(*) FROM cheese")
    suspend fun getAllCheesesCount(): Int

    @Query("""
        SELECT cheese.*, 
               milk.milkName, 
               cheese_type.typeName, 
               mould.mouldType, 
               country.countryName
        FROM cheese
        INNER JOIN milk ON cheese.cMilkId = milk.milkId
        INNER JOIN cheese_type ON cheese.cTypeId = cheese_type.typeId
        INNER JOIN mould ON cheese.cMouldId = mould.mouldId
        INNER JOIN country ON cheese.cCountryId = country.countryId
        WHERE cheese.cheeseId = :cheeseId
    """)
    suspend fun getCheeseWithDetails(cheeseId: Int): CheeseWithDetails?
}

