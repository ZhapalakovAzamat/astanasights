package com.example.astanasights.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.astanasights.model.City
import com.example.astanasights.ui.theme.AstanaSightsTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import com.example.astanasights.R
import com.example.astanasights.data.LocalCityDataProvider

@Composable
fun CityList(
    citys: List<City>,
    onClick: (City) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(8.dp)
) {
    LazyColumn(
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium)),
        modifier = modifier
    ) {
        items(citys, key = { city -> city.id }) { city ->
            CityListItem(
                city = city,
                onItemClick = onClick
            )
        }
    }
}

@Preview
@Composable
fun CityListPreview() {
    AstanaSightsTheme {
        CityList(
            citys = LocalCityDataProvider.getCityData(),
            onClick = {}
        )
    }
}