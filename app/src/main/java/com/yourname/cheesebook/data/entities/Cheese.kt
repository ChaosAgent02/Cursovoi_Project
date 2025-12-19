package com.yourname.cheesebook.data.entities
import androidx.room.*
@Entity(
    tableName = "cheese",
    foreignKeys = [
        ForeignKey(
            entity = Milk::class,
            parentColumns = ["milkId"],
            childColumns = ["cMilkId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CheeseType::class,
            parentColumns = ["typeId"],
            childColumns = ["cTypeId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Mould::class,
            parentColumns = ["mouldId"],
            childColumns = ["cMouldId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Country::class,
            parentColumns = ["countryId"],
            childColumns = ["cCountryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["cheeseName"], unique = true),
        Index(value = ["cMilkId"]),
        Index(value = ["cTypeId"]),
        Index(value = ["cMouldId"]),
        Index(value = ["cCountryId"])
    ]
)
data class Cheese (
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "cheeseId")
    val cheeseId: Int,

    @ColumnInfo(name = "cheeseName")
    val cheeseName: String,

    @ColumnInfo(name = "calories")
    val calories: Double,

    @ColumnInfo(name = "protein")
    val protein: Double,

    @ColumnInfo(name = "fats")
    val fats: Double,

    @ColumnInfo(name = "carbon")
    val carbon: Double,

    @ColumnInfo(name = "fatContent")
    val fatContent: Int,

    @ColumnInfo(name = "cMilkId")
    val cMilkId: Int,

    @ColumnInfo(name = "cTypeId")
    val cTypeId: Int,

    @ColumnInfo(name = "cMouldId")
    val cMouldId: Int,

    @ColumnInfo(name = "cCountryId")
    val cCountryId: Int,

    @ColumnInfo(name = "history")
    val history: String,

    @ColumnInfo(name = "cheeseDescription")
    val cheeseDescription: String,

    @ColumnInfo(name = "taste")
    val taste: String,

    @ColumnInfo(name = "benefits")
    val benefits: String,

    @ColumnInfo(name = "contra")
    val contra: String,

    @ColumnInfo(name = "cook")
    val cook: String,

    @ColumnInfo(name = "wine")
    val wine: String
)