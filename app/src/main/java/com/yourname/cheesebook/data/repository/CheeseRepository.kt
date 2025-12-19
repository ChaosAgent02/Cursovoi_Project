package com.yourname.cheesebook.data.repository

import com.yourname.cheesebook.data.dao.*
import com.yourname.cheesebook.data.entities.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CheeseRepository @Inject constructor(
    private val cheeseDao: CheeseDao,
    private val milkDao: MilkDao,
    private val typeDao: CheeseTypeDao,
    private val countryDao: CountryDao,
    private val mouldDao: MouldDao
) {




    fun getAllCheeses(): Flow<List<Cheese>> = cheeseDao.getAllCheeses()


    fun searchCheeses(query: String): Flow<List<Cheese>> = cheeseDao.searchCheeses(query)


    suspend fun getCheeseById(id: Int): Cheese? = withContext(Dispatchers.IO) {
        cheeseDao.getCheeseById(id)
    }


    suspend fun getCheeseWithDetails(cheeseId: Int): CheeseWithDetails? =
        withContext(Dispatchers.IO) {
            cheeseDao.getCheeseWithDetails(cheeseId)
        }

    fun getCheesesByType(typeId: Int): Flow<List<Cheese>> =
        cheeseDao.getCheesesByType(typeId)

    fun getCheesesByMould(mouldId: Int): Flow<List<Cheese>> =
        cheeseDao.getCheesesByMould(mouldId)

    fun getCheesesByMilk(milkId: Int): Flow<List<Cheese>> =
        cheeseDao.getCheesesByMilk(milkId)

    fun getCheesesByCountry(countryId: Int): Flow<List<Cheese>> =
        cheeseDao.getCheesesByCountry(countryId)

    suspend fun getAllMilks(): List<Milk> = withContext(Dispatchers.IO) {
        milkDao.getAllMilks()
    }

    suspend fun getAllTypes(): List<CheeseType> = withContext(Dispatchers.IO) {
        typeDao.getAllTypes()
    }

    suspend fun getAllCountries(): List<Country> = withContext(Dispatchers.IO) {
        countryDao.getAllCountries()
    }

    suspend fun getAllMoulds(): List<Mould> = withContext(Dispatchers.IO) {
        mouldDao.getAllMoulds()
    }
}