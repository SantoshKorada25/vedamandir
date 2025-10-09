package com.santosh.vedamandir.presentation.nav
import androidx.annotation.DrawableRes
import com.santosh.vedamandir.R

sealed class Screen(val route: String, val label: String, @DrawableRes val icon: Int) {
    object Home : Screen("home", "Home", R.drawable.home)
    object Orders : Screen("orders", "Orders", R.drawable.orders)
    object Login : Screen("login", "Login", R.drawable.login)
    object OtpVerify : Screen("otp_verify", "Verify", R.drawable.home)
    object Payment : Screen("payment/{orderId}" , "Payment", R.drawable.cashless_payment) {
        fun createRoute(orderId: Long) = "payment/$orderId"
    }
    object Profile : Screen("profile","Profile",R.drawable.boy)
}
