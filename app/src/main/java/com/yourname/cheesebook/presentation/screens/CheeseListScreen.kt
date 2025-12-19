package com.yourname.cheesebook.presentation.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.yourname.cheesebook.R
import com.yourname.cheesebook.presentation.navigation.Screen
import com.yourname.cheesebook.presentation.viewmodels.CheeseViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheeseListScreen(
    navController: NavController,
    viewModel: CheeseViewModel = hiltViewModel()
) {
    val cheeses by viewModel.allCheeses.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var showSearchBar by remember { mutableStateOf(false) }

    val displayedCheeses = if (searchQuery.isNotEmpty()) searchResults else cheeses

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (showSearchBar) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = {
                                searchQuery = it
                                if (it.isNotBlank()) {
                                    viewModel.searchCheeses(it)
                                }
                            },
                            placeholder = { Text("Поиск сыра...") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent
                            )
                        )
                    } else {
                        Text("🧀 Сыры мира")
                    }
                },
                actions = {
                    IconButton(onClick = { showSearchBar = !showSearchBar }) {
                        Icon(
                            if (showSearchBar) Icons.Default.FilterList else Icons.Default.Search,
                            contentDescription = if (showSearchBar) "Фильтры" else "Поиск"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (displayedCheeses.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (searchQuery.isNotEmpty()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🧐 Сыры не найдены")
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Попробуйте другой запрос",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    } else {
                        CircularProgressIndicator()
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(150.dp),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(displayedCheeses, key = { it.cheeseId }) { cheese ->

                        CheeseCard(
                            cheese = cheese,
                            onClick = {
                                navController.navigate(Screen.CheeseDetail.route + "/${cheese.cheeseId}")
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheeseCard(
    cheese: com.yourname.cheesebook.data.entities.Cheese,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 180.dp, max = 250.dp),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                val imageResource = remember(cheese.cheeseId) {
                    getCheeseImageResource(cheese.cheeseId)
                }

                AsyncImage(
                    model = imageResource,
                    contentDescription = cheese.cheeseName,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    error = androidx.compose.ui.res.painterResource(R.drawable.cheese_default)
                )

                Box(
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.TopEnd)
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ) {
                        Text(
                            text = "${cheese.calories.toInt()} ккал",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = cheese.cheeseName,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Жирность: ${cheese.fatContent}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
        5 -> R.drawable.cheese_5
        6 -> R.drawable.cheese_6
        7 -> R.drawable.cheese_7
        8 -> R.drawable.cheese_8
        9 -> R.drawable.cheese_9
        10 -> R.drawable.cheese_10
        11 -> R.drawable.cheese_11
        12 -> R.drawable.cheese_12
        13 -> R.drawable.cheese_13
        14 -> R.drawable.cheese_14
        15 -> R.drawable.cheese_15
        16 -> R.drawable.cheese_16
        17 -> R.drawable.cheese_17
        18 -> R.drawable.cheese_18
        19 -> R.drawable.cheese_19
        20 -> R.drawable.cheese_20
        21 -> R.drawable.cheese_21
        22 -> R.drawable.cheese_22
        23 -> R.drawable.cheese_23
        24 -> R.drawable.cheese_24
        25 -> R.drawable.cheese_25
        26 -> R.drawable.cheese_26
        27 -> R.drawable.cheese_27
        else -> R.drawable.cheese_default
    }
}

