package com.santosh.vedamandir.presentation.nav

import androidx.annotation.DrawableRes
import com.santosh.vedamandir.R

sealed class Screen(val route: String, val label: String, @DrawableRes val icon: Int) {
    object Home : Screen("home", "Home", R.drawable.home)
    object Dosha : Screen("dosha", "Dosha", R.drawable.dosha)
    object Panchangam : Screen("panchangam", "Panchangam", R.drawable.panchangam)
    object Orders : Screen("orders", "Orders", R.drawable.orders)

    object Login : Screen("login", "Login", R.drawable.home)
    object OtpVerify : Screen("otp_verify", "Verify", R.drawable.home)
}
