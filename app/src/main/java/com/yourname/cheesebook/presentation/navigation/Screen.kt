package com.yourname.cheesebook.presentation.navigation

sealed class Screen(val route: String) {
    object CheeseList : Screen("cheese_list")
    object CheeseDetail : Screen("cheese_detail")
}
