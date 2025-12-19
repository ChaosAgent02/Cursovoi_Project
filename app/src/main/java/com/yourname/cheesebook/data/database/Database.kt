package com.yourname.cheesebook.data.database
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.yourname.cheesebook.data.dao.*
import com.yourname.cheesebook.data.entities.*

@Database(
    entities = [
        Cheese::class,
        Milk::class,
        CheeseType::class,
        Country::class,
        Mould::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CheeseDatabase : RoomDatabase() {

    abstract fun cheeseDao(): CheeseDao
    abstract fun milkDao(): MilkDao
    abstract fun cheeseTypeDao(): CheeseTypeDao
    abstract fun countryDao(): CountryDao
    abstract fun mouldDao(): MouldDao

    companion object {
        @Volatile
        private var INSTANCE: CheeseDatabase? = null

        fun getDatabase(context: Context): CheeseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CheeseDatabase::class.java,
                    "cheese_book.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

