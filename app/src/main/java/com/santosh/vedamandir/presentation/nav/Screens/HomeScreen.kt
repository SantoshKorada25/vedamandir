package com.santosh.vedamandir.presentation.nav.Screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.santosh.vedamandir.R // Assuming your resources are here
import com.santosh.vedamandir.presentation.home.HomeViewModel
import com.santosh.vedamandir.presentation.nav.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, onLogout: () -> Unit, vm: HomeViewModel = hiltViewModel()) {
    val scope = rememberCoroutineScope()
    // Use a scaffold with a top-left drawer icon and a drawer content provided by AppDrawer (we provide simple inline here)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(drawerState = drawerState, drawerContent = {
        // Reuse the AppDrawer composable earlier (or inline)
       AppDrawer(onHomeClick = {
            scope.launch { drawerState.close() }
        }, onLogout = {
            scope.launch {
                drawerState.close()
                // ensure drawer closes before sign-out to avoid flicker
                kotlinx.coroutines.delay(220)
                onLogout()
            }
        })
    }) {
        Scaffold(topBar = {
            TopAppBar(title = { Text("Home") }, navigationIcon = {
                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                    Icon(Icons.Default.Menu, contentDescription = "Menu")
                }
            })
        }, bottomBar = {
            BottomBar(navController = navController)
        }) { padding ->
            Column(modifier = Modifier.padding(padding).padding(16.dp)) {
                Text("Available Poojas", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(12.dp))
                vm.pujas.forEach { puja ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable {
                        // create order and navigate to payment
                        vm.createOrderForPuja(puja) { orderId ->
                            navController.navigate(Screen.Payment.createRoute(orderId))
                        }
                    }) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(puja.name, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(puja.description)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("₹ ${puja.amount}", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomBar(navController: NavHostController) {
    val items = listOf(Screen.Home, Screen.Orders)
    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(icon = { /* icon */ Text(screen.route) }, label = { Text(screen.route) }, selected = false, onClick = {
                navController.navigate(screen.route) {
                    popUpTo(navController.graph.findStartDestination().id)
                    launchSingleTop = true
                }
            })
        }
    }
}

@Composable
fun AppDrawer(
    onHomeClick: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
            .padding(16.dp)
    ) {
        // Header Logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.vedamandir_logo),
                contentDescription = "App Logo",
                modifier = Modifier.fillMaxWidth(0.6f)
            )
        }

        Divider(color = Color(0xFFAB47BC), thickness = 1.dp)
        Spacer(Modifier.height(24.dp))

        // Menu Item: Home
        DrawerItem(
            icon = { Icon(Icons.Filled.Home, contentDescription = null, tint = Color(0xFF6A1B9A)) },
            text = "Home",
            onClick = onHomeClick
        )

        Spacer(Modifier.weight(1f))

        Divider(color = Color(0xFFAB47BC), thickness = 1.dp)
        Spacer(Modifier.height(16.dp))

        // Menu Item: Logout
        DrawerItem(
            icon = { Icon(Icons.Filled.ExitToApp, contentDescription = null, tint = Color(0xFFD32F2F)) },
            text = "Logout",
            textColor = Color(0xFFD32F2F),
            onClick = onLogout
        )
    }
}

@Composable
private fun DrawerItem(
    icon: @Composable () -> Unit,
    text: String,
    textColor: Color = Color.Black,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon()
        Spacer(Modifier.width(16.dp))
        Text(text, fontWeight = FontWeight.Medium, color = textColor)
    }
}