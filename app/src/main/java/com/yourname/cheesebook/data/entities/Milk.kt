package com.yourname.cheesebook.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "milk")
data class Milk(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "milkId")
    val milkId: Int,

    @ColumnInfo(name = "milkName")
    val milkName: String
)