package com.yourname.cheesebook.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.cheesebook.data.repository.CheeseRepository
import com.yourname.cheesebook.data.entities.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CheeseViewModel @Inject constructor(
    private val repository: CheeseRepository
) : ViewModel() {



    private val _allCheeses = MutableStateFlow<List<Cheese>>(emptyList())
    val allCheeses: StateFlow<List<Cheese>> = _allCheeses.asStateFlow()


    private val _searchResults = MutableStateFlow<List<Cheese>>(emptyList())
    val searchResults: StateFlow<List<Cheese>> = _searchResults.asStateFlow()


    private val _selectedCheese = MutableStateFlow<CheeseWithDetails?>(null)
    val selectedCheese: StateFlow<CheeseWithDetails?> = _selectedCheese.asStateFlow()


    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()



    private val _milks = MutableStateFlow<List<Milk>>(emptyList())
    val milks: StateFlow<List<Milk>> = _milks.asStateFlow()

    private val _types = MutableStateFlow<List<CheeseType>>(emptyList())
    val types: StateFlow<List<CheeseType>> = _types.asStateFlow()

    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries: StateFlow<List<Country>> = _countries.asStateFlow()

    private val _moulds = MutableStateFlow<List<Mould>>(emptyList())
    val moulds: StateFlow<List<Mould>> = _moulds.asStateFlow()


    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {

            repository.getAllCheeses().collect { cheeses ->
                _allCheeses.value = cheeses
            }


            _milks.value = repository.getAllMilks()
            _types.value = repository.getAllTypes()
            _countries.value = repository.getAllCountries()
            _moulds.value = repository.getAllMoulds()
        }
    }

    fun searchCheeses(query: String) {
        viewModelScope.launch {
            if (query.isBlank()) {
                _searchResults.value = emptyList()
            } else {
                repository.searchCheeses(query).collect { cheeses ->
                    _searchResults.value = cheeses
                }
            }
        }
    }

    fun filterByType(typeId: Int) {
        viewModelScope.launch {
            repository.getCheesesByType(typeId).collect { cheeses ->
                _searchResults.value = cheeses
            }
        }
    }

    fun filterByMould(mouldId: Int) {
        viewModelScope.launch {
            repository.getCheesesByMould(mouldId).collect { cheeses ->
                _searchResults.value = cheeses
            }
        }
    }

    fun filterByMilk(milkId: Int) {
        viewModelScope.launch {
            repository.getCheesesByMilk(milkId).collect { cheeses ->
                _searchResults.value = cheeses
            }
        }
    }

    fun filterByCountry(countryId: Int) {
        viewModelScope.launch {
            repository.getCheesesByCountry(countryId).collect { cheeses ->
                _searchResults.value = cheeses
            }
        }
    }

    fun loadCheeseDetails(cheeseId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val details = repository.getCheeseWithDetails(cheeseId)
                _selectedCheese.value = details
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun clearFilters() {
        _searchResults.value = emptyList()
    }
}

