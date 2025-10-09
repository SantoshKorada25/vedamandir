package com.santosh.vedamandir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import com.santosh.vedamandir.presentation.nav.AppRoot
import com.santosh.vedamandir.presentation.nav.Screen
import com.santosh.vedamandir.ui.theme.VedaMandirTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        firebaseAuth = FirebaseAuth.getInstance()

        setContent {
            VedaMandirTheme {
                val navController = rememberNavController()
                val authState = remember { MutableStateFlow(firebaseAuth.currentUser != null) }
                val scope = rememberCoroutineScope()

                // Listen to Firebase Auth changes once
                DisposableEffect(Unit) {
                    val listener = FirebaseAuth.AuthStateListener { auth ->
                        scope.launch { authState.emit(auth.currentUser != null) }
                    }
                    firebaseAuth.addAuthStateListener(listener)
                    onDispose { firebaseAuth.removeAuthStateListener(listener) }
                }

                // Navigate in response to auth changes — centralized, avoids double navigation/flicker
                LaunchedEffect(authState) {
                    authState.collectLatest { loggedIn ->
                        if (loggedIn) {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(0)
                                launchSingleTop = true
                            }
                        } else {
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0)
                                launchSingleTop = true
                            }
                        }
                    }
                }

                AppRoot(navController = navController, onLogoutRequested = {
                    // close drawer first handled in UI, here just sign out
                    firebaseAuth.signOut()
                })
            }
        }
    }
}
