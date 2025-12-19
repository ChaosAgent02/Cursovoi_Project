package com.yourname.cheesebook.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mould")
data class Mould(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "mouldId")
    val mouldId: Int,

    @ColumnInfo(name = "mouldType")
    val mouldType: String
)