package com.example.astanasights.data

import com.example.astanasights.R
import com.example.astanasights.model.City

object LocalCityDataProvider {
    val defaultCity = getCityData()[0]

    fun getCityData(): List<City> {
        return listOf(
            City(
                id = 1,
                titleResourceId = R.string.horse_meat,
                subtitleResourceId = R.string.horse_eaten,
                address = 5,
                fastFood = true,
                imageResourceId = R.drawable.horses_in_the_city,
                publicImageBanner = R.drawable.adp,
                cityDetails = R.string.information,
            ),
            City(
                id = 2,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.vftw,
                publicImageBanner = R.drawable.fog,
                cityDetails = R.string.information,
            ),
            City(
                id = 3,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.sphere,
                publicImageBanner = R.drawable.basement,
                cityDetails = R.string.information,
            ),
            City(
                id = 4,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.binom,
                publicImageBanner = R.drawable.winter_again,
                cityDetails = R.string.information,
            ),
            City(
                id = 5,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.vftw4,
                publicImageBanner = R.drawable.vftw3,
                cityDetails = R.string.information,
            ),
            City(
                id = 6,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.minaret,
                publicImageBanner = R.drawable.first_lrt_station,
                cityDetails = R.string.information,
            ),
            City(
                id = 7,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.vftw4,
                publicImageBanner = R.drawable.ice_rink,
                cityDetails = R.string.information,
            ),
            City(
                id = 8,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.not_my_circus_not_my_monkeys,
                publicImageBanner = R.drawable.let_is_go,
                cityDetails = R.string.information,
            ),
            City(
                id = 9,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.embankment,
                publicImageBanner = R.drawable.bayterek,
                cityDetails = R.string.information,
            ),
            City(
                id = 10,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.astana_ballet,
                publicImageBanner = R.drawable.astana_moll,
                cityDetails = R.string.information,
            ),
            City(
                id = 11,
                titleResourceId = R.string.information,
                subtitleResourceId = R.string.information,
                address = R.string.information,
                fastFood = true,
                imageResourceId = R.drawable.looks_like_three_suns,
                publicImageBanner = R.drawable.looks_like_a_tesseract,
                cityDetails = R.string.information,
            )
        )
    }
}