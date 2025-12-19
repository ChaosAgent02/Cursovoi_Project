package com.yourname.cheesebook

import android.app.Application
import com.yourname.cheesebook.data.database.CheeseDatabase
import com.yourname.cheesebook.data.repository.CheeseRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class CheeseBookApplication : Application() {

    val database by lazy {
        CheeseDatabase.getDatabase(this)
    }

    val repository by lazy {
        CheeseRepository(
            database.cheeseDao(),
            database.milkDao(),
            database.cheeseTypeDao(),
            database.countryDao(),
            database.mouldDao()
        )
    }
}
