package com.yourname.cheesebook.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.yourname.cheesebook.R
import com.yourname.cheesebook.data.entities.Cheese

@Composable
fun CheeseCard(
    cheese: Cheese,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = getCheeseImageResource(cheese.cheeseId)
                ),
                contentDescription = cheese.cheeseName,
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 16.dp),
                contentScale = ContentScale.Crop
            )
            Column {
                Text(
                    text = cheese.cheeseName,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Калории: ${cheese.calories} ккал",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Белки: ${cheese.protein}г, Жиры: ${cheese.fats}г",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

fun getCheeseImageResource(cheeseId: Int): Int {
    return when (cheeseId) {
        2 -> R.drawable.cheese_2
        3 -> R.drawable.cheese_3
        4 -> R.drawable.cheese_4
        // ... добавьте остальные
        else -> R.drawable.ic_launcher_foreground // заглушка
    }
}
