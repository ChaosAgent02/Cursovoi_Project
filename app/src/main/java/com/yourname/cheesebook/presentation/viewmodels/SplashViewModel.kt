package com.yourname.cheesebook.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.cheesebook.data.database.DatabaseInitializer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val databaseInitializer: DatabaseInitializer
) : ViewModel() {

    fun initializeDatabase(onComplete: () -> Unit) {
        viewModelScope.launch {
            databaseInitializer.initializeIfEmpty()
            onComplete()
        }
    }
}
