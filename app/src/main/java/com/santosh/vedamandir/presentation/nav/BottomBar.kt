package com.santosh.vedamandir.presentation.nav


import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

@Composable
fun VedaBottomBar(navController: NavController, modifier: Modifier = Modifier) {
    val items = listOf(
        Screen.Home,
        Screen.Dosha,
        Screen.Panchangam,
        Screen.Orders
    )
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route
    val iconSize = 24.dp

    NavigationBar(modifier = modifier) {
        items.forEach { screen ->
            val selected = currentRoute == screen.route
            // Use NavigationBarItem for Material 3 items
            NavigationBarItem(
                icon = {
                    Icon(
                        painterResource(id = screen.icon),
                        contentDescription = screen.label,
                        modifier = Modifier.size(iconSize)
                    )
                },
                label = {
                    Text(screen.label)
                },
                selected = selected,
                onClick = {
                    navController.navigate(screen.route) {
                        // popUpTo start destination to avoid building back stack
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination when reselecting the same item
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                }
            )
        }
    }
}


