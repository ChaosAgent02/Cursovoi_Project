package com.yourname.cheesebook.data.entities

import androidx.room.ColumnInfo
import androidx.room.Embedded

data class CheeseWithDetails(
    @Embedded
    val cheese: Cheese,

    @ColumnInfo(name = "milkName")
    val milkName: String,

    @ColumnInfo(name = "typeName")
    val typeName: String,

    @ColumnInfo(name = "mouldType")
    val mouldType: String,

    @ColumnInfo(name = "countryName")
    val countryName: String
)
