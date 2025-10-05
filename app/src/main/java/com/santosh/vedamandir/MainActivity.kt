package com.santosh.vedamandir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import com.santosh.vedamandir.presentation.nav.Screen
import com.santosh.vedamandir.presentation.nav.Screens.HomeScreen
import com.santosh.vedamandir.presentation.nav.Screens.OrdersScreen
import com.santosh.vedamandir.presentation.nav.Screens.OtpVerifyScreen
import com.santosh.vedamandir.presentation.nav.VedaBottomBar
import com.santosh.vedamandir.presentation.nav.login.LoginScreen
import com.santosh.vedamandir.ui.theme.VedaMandirTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

//@AndroidEntryPoint
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            VedaMandirTheme {
//                val navController = rememberNavController()
//
//                // Decide start destination based on auth state
//                val firebaseAuth = FirebaseAuth.getInstance()
//                val start = if (firebaseAuth.currentUser != null) Screen.Home.route else Screen.Login.route
//
//                // 🛑 STEP 1: Manage the Drawer State and Coroutine Scope
//                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//                val scope = rememberCoroutineScope()
//
//                ModalNavigationDrawer(
//                    drawerState = drawerState,
//                    drawerContent = {
//                        AppDrawer(
//                            navController = navController,
//                            closeDrawer = { scope.launch { drawerState.close() } }
//                        )
//                    }
//                ) {
//
//                    Scaffold(
//                        bottomBar = {
//                            // Show bottom bar only when on main app routes (home/dosha/panchangam/categories/orders)
//                            val currentRoute =
//                                navController.currentBackStackEntryFlow.collectAsState(initial = null).value?.destination?.route
//                            if (currentRoute in listOf(
//                                    Screen.Home.route,
//                                    Screen.Dosha.route,
//                                    Screen.Panchangam.route,
//                                    Screen.Orders.route
//                                )
//                            ) {
//                                VedaBottomBar(navController)
//                            }
//                        }
//                    ) { padding ->
//                        NavHost(
//                            navController = navController,
//                            startDestination = start,
//                            modifier = Modifier.padding(padding)
//                        ) {
//                            composable(Screen.Login.route) { LoginScreen(navController) }
//                            composable(Screen.OtpVerify.route) { OtpVerifyScreen(navController) }
//                            composable(Screen.Home.route) { HomeScreen(navController) }
//                            composable(Screen.Dosha.route) { /*...*/ }
//                            composable(Screen.Panchangam.route) { /*...*/ }
//                            // composable(Screen.Categories.route) { /*...*/ }
//                            composable(Screen.Orders.route) { OrdersScreen(navController) }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VedaMandirTheme {
                val navController = rememberNavController()
                val firebaseAuth = FirebaseAuth.getInstance()
                val start = if (firebaseAuth.currentUser != null) Screen.Home.route else Screen.Login.route
                // 🛑 STEP 1: Manage the Drawer State and Coroutine Scope
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                // 🛑 STEP 2: Handle the Back Press to close the drawer
                        BackHandler(enabled = drawerState.isOpen) {
                            scope.launch {
                                drawerState.close()
                            }
                        }
                // Routes where the Bottom Bar is visible
                val mainRoutes = remember { listOf(Screen.Home.route, Screen.Dosha.route, Screen.Panchangam.route, Screen.Orders.route) }

                // Routes where the Top Bar/Drawer Icon should be visible
                val routesWithDrawer = remember { mainRoutes + listOf("profile_route", "settings_route", "about_route") }

                // 🛑 STEP 2: Wrap the entire Scaffold in ModalNavigationDrawer
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        AppDrawer(
                            navController = navController,
                            // Pass the function to close the drawer
                            closeDrawer = { scope.launch { drawerState.close() } },
                            onLogout ={ FirebaseAuth.getInstance().signOut()}
                        )
                    }
                ) {
                    Scaffold(
                        topBar = {
                            // Only show the Top Bar/Menu Icon on screens where it's needed
                            val currentRoute = navController.currentBackStackEntryFlow
                                .collectAsState(initial = null).value?.destination?.route

                            if (currentRoute in routesWithDrawer) {
                                TopAppBar(
                                    title = { Text("VedaMandir") },
                                    navigationIcon = {
                                        IconButton(
                                            // 🛑 STEP 3: Button to open the drawer
                                            onClick = { scope.launch { drawerState.open() } }
                                        ) {
                                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
                                        }
                                    }
                                )
                            }
                        },
                        bottomBar = {
                            // Existing Bottom Bar Logic
                            val currentRoute = navController.currentBackStackEntryFlow
                                .collectAsState(initial = null).value?.destination?.route

                            if (currentRoute in mainRoutes) {
                                VedaBottomBar(navController)
                            }
                        }
                    ) { padding ->
                        NavHost(
                            navController = navController,
                            startDestination = start,
                            modifier = Modifier.padding(padding)
                        ) {
                            // Existing Routes
                            composable(Screen.Login.route) { LoginScreen(navController) }
                            composable(Screen.OtpVerify.route) { OtpVerifyScreen(navController) }
                            composable(Screen.Home.route) { HomeScreen(navController) }
                            composable(Screen.Dosha.route) { /*...*/ }
                            composable(Screen.Panchangam.route) { /*...*/ }
                            composable(Screen.Orders.route) { OrdersScreen(navController) }

                            // 🛑 STEP 4: Add New Drawer Routes
                            composable("profile_route") { /* ProfileScreen(navController) */ }
                            composable("settings_route") { /* SettingsScreen(navController) */ }
                            composable("about_route") { /* AboutScreen(navController) */ }
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun AppDrawer(
    navController: NavController,
    closeDrawer: () -> Unit,
    onLogout:() -> Unit
) {
    ModalDrawerSheet {
        // App Name / Logo Header
        Text(
            "Veda Mandir",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(24.dp)
        )
        Divider()

        // --- Global Menu Items ---
        NavigationDrawerItem(
            label = { Text("Profile") },
            selected = false,
            onClick = {
                // Navigate to Profile screen and close the drawer
                navController.navigate("profile_route")
                closeDrawer()
            },
            icon = { Icon(Icons.Default.AccountCircle, contentDescription = null) }
        )
        NavigationDrawerItem(
            label = { Text("Settings") },
            selected = false,
            onClick = {
                // Navigate to Settings screen and close the drawer
                navController.navigate("settings_route")
                closeDrawer()
            },
            icon = { Icon(Icons.Default.Settings, contentDescription = null) }
        )
        NavigationDrawerItem(
            label = { Text("About App") },
            selected = false,
            onClick = {
                // Navigate to About screen and close the drawer
                navController.navigate("about_route")
                closeDrawer()
            },
            icon = { Icon(Icons.Default.Info, contentDescription = null) }
        )

        Spacer(modifier = Modifier.height(16.dp)) // Add some space before Logout
        NavigationDrawerItem(
            label = { Text("Logout" , color = Color.Red) },
            selected = false,
            onClick = {
                // 1. Perform the actual Firebase/backend logout
                onLogout()

                // 2. Navigate user to the Login screen
                navController.navigate(Screen.Login.route) {
                    // Clear the back stack so the user can't go back to the app
                    popUpTo(navController.graph.id) { inclusive = true }
                }

                // 3. Close the drawer
                closeDrawer()
            },
            icon = {
                // Using the composable Icon element with a drawable resource
                Icon(Icons.Filled.ExitToApp, contentDescription = "Logout")
            }
        )
    }
}


