package com.example.astanasights.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.astanasights.R
import com.example.astanasights.ui.utils.CitysContentType

@Composable
fun CityApp(
    windowSize: WindowWidthSizeClass,
    onBackPressed: () -> Unit
) {
    val viewModel: CityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val contentType = when (windowSize) {
        WindowWidthSizeClass.Compact,
        WindowWidthSizeClass.Medium -> CitysContentType.ListOnly

        WindowWidthSizeClass.Expanded -> CitysContentType.ListAndDetail
        else -> CitysContentType.ListOnly
    }
    Scaffold(
        topBar = {
            CityAppBar(
                isShowingListPage = uiState.isShowingListPage,
                onBackButtonClick = {viewModel.navigateToListPage()},
                windowSize = windowSize
            )
        }
    ) { innerPadding ->
        if (contentType == CitysContentType.ListAndDetail) {
            CitysListAndDetails(
                citys = uiState.citysList,
                selectedCity = uiState.currentCity,
                onClick = {
                    viewModel.updateCurrentCity(it)
                },
                onBackPressed = onBackPressed,
                contentPadding = innerPadding,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            if (uiState.isShowingListPage) {
                CityList(
                    citys = uiState.citysList,
                    onClick = {
                        viewModel.updateCurrentCity(it)
                        viewModel.navigateToDetailPage()
                    },
                    contentPadding = innerPadding,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = dimensionResource(R.dimen.padding_medium),
                            start = dimensionResource(R.dimen.padding_medium),
                            end = dimensionResource(R.dimen.padding_medium)
                        )
                )
            } else {
                CityDetail(
                    selectedCity = uiState.currentCity,
                    onBackPressed = {viewModel.navigateToListPage()},
                    contentPadding = innerPadding,
                )
            }
        }

    }

}