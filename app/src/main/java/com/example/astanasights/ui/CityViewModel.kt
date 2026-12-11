package com.example.astanasights.ui

import androidx.lifecycle.ViewModel
import com.example.astanasights.data.LocalCityDataProvider
import com.example.astanasights.model.City
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CityViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(
        CityUiState(
            citysList = LocalCityDataProvider.getCityData(),
            currentCity = LocalCityDataProvider.getCityData().getOrElse(0) {
                LocalCityDataProvider.defaultCity
            }
        )
    )
    val uiState: StateFlow<CityUiState> = _uiState

    fun updateCurrentCity(selectedCity: City) {
        _uiState.update {
            it.copy(currentCity = selectedCity)
        }
    }

    fun navigateToListPage() {
        _uiState.update {
            it.copy(isShowingListPage = true)
        }
    }

    fun navigateToDetailPage() {
        _uiState.update {
            it.copy(isShowingListPage = true)
        }
    }
}

data class CityUiState(
    val citysList: List<City> = emptyList(),
    val currentCity: City = LocalCityDataProvider.defaultCity,
    val isShowingListPage: Boolean = true
)