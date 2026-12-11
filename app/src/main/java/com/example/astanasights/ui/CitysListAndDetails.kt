package com.example.astanasights.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.astanasights.R
import com.example.astanasights.data.LocalCityDataProvider
import com.example.astanasights.model.City
import com.example.astanasights.ui.theme.AstanaSightsTheme

@Composable
fun CitysListAndDetails(
    citys: List<City>,
    selectedCity: City,
    onClick: (City) -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    Row(modifier = modifier) {
        CityList(
            citys = citys,
            onClick = onClick,
            contentPadding = PaddingValues(
                top = contentPadding.calculateTopPadding(),
            ),
            modifier = Modifier
                .weight(2f)
                .padding(horizontal = dimensionResource(R.dimen.padding_medium))
        )
        CityDetail(
            selectedCity = selectedCity,
            modifier = Modifier.weight(3f),
            contentPadding = PaddingValues(
                top = contentPadding.calculateTopPadding(),
            ),
            onBackPressed = onBackPressed
        )
    }
}

@Preview
@Composable
fun CitysListAndDetailsPteview() {
    AstanaSightsTheme {
        Surface {
            CitysListAndDetails(
                citys = LocalCityDataProvider.getCityData(),
                selectedCity = LocalCityDataProvider.getCityData().getOrElse(0) {
                    LocalCityDataProvider.defaultCity
                },
                onClick = { TODO() },
                onBackPressed = { TODO() },
            )
        }
    }
}