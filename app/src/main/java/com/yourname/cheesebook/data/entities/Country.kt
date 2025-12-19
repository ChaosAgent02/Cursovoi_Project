package com.yourname.cheesebook.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "country")
data class Country(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "countryId")
    val countryId: Int,

    @ColumnInfo(name = "countryName")
    val countryName: String
)
