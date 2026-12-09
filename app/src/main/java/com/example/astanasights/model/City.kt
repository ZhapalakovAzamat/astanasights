package com.example.astanasights.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class City(
    val id: Int,
    @StringRes val titleResourceId: Int,
    @StringRes val subtitleResourceId: Int,
    val address: Int,
    val fastFood: Boolean,
    @DrawableRes val imageResourceId: Int,
    @DrawableRes val publicImageBanner: Int,
    @StringRes val cityDetails: Int
)