package com.yourname.cheesebook.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cheese_type")
data class CheeseType(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "typeId")
    val typeId: Int,

    @ColumnInfo(name = "typeName")
    val typeName: String
)
