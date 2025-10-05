package com.santosh.vedamandir.presentation.nav.login

import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.santosh.vedamandir.presentation.nav.auth.AuthViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.hilt.navigation.compose.hiltViewModel
import com.santosh.vedamandir.R
import com.santosh.vedamandir.data.auth.AuthResult
import com.santosh.vedamandir.presentation.nav.Screen

//@Composable
//fun LoginScreen(navController: NavController, viewModel: AuthViewModel = hiltViewModel(LocalContext.current as ComponentActivity)) {
//    val context = LocalContext.current
//    val activity = (LocalContext.current as? Activity)
//    var phoneNumber by rememberSaveable { mutableStateOf("") }
//    val sendState by viewModel.sendOtpState.collectAsState()
//
//    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
//        Text(text = "Welcome to VedaMandir", style = MaterialTheme.typography.bodyLarge)
//        Spacer(Modifier.height(12.dp))
//        OutlinedTextField(
//            value = phoneNumber,
//            onValueChange = { phoneNumber = it },
//            label = { Text("Phone number (+91...)") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
//            singleLine = true
//        )
//        Spacer(Modifier.height(12.dp))
//        Button(onClick = {
//            val activityNonNull = activity ?: return@Button
//            if (phoneNumber.isNotBlank()) viewModel.startPhoneAuth(phoneNumber, activityNonNull)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text("Send OTP")
//        }
//
//        when (sendState) {
//            is AuthResult.Loading -> {
//                Spacer(Modifier.height(8.dp))
//                CircularProgressIndicator()
//            }
//            is AuthResult.Sent -> {
//                // navigate to OTP screen
//                LaunchedEffect(sendState) {
//                    navController.navigate(Screen.OtpVerify.route)
//                }
//            }
//            is AuthResult.Error -> {
//                val message = (sendState as AuthResult.Error).message ?: "Error sending OTP"
//                Spacer(Modifier.height(8.dp))
//                Text(message, color = Color.Red)
//            }
//            else -> {}
//        }
//    }
//}
//


@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel =hiltViewModel(LocalContext.current as ComponentActivity)
) {
    val context = LocalContext.current
    val activity = (LocalContext.current as? ComponentActivity)
    var phoneNumber by rememberSaveable { mutableStateOf("") }
    val sendState by viewModel.sendOtpState.collectAsState()
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.venkateswara), // ⬅️ Replace with your image
            contentDescription = "Background pattern or theme image",
            modifier = Modifier
                .matchParentSize() // Fills the entire Box (Screen)
                .alpha(0.5f), // ⬅️ Set low visibility (15% opacity). Adjust this value (0.05f to 0.3f)
            contentScale = ContentScale.Crop // Scales the image to fill the bounds without distortion
        )
        // 1. Theme-Inspired Background
        Surface(
            modifier = Modifier.matchParentSize(),
            color = Color(0xFFF0F0FF).copy(alpha = 0.8f) // A very light, soothing color (pale lavender/blue)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp, vertical = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // 2. LOGO and Tagline
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Placeholder for your actual Logo image
                    Image(
                        painter = painterResource(id = R.drawable.vedamandir_logo), // Your actual logo
                        contentDescription = "VedaMandir Logo",
                        modifier = Modifier
                            .fillMaxWidth() // Make it take the full width of the parent
                            .height(40.dp)   // Set a small fixed height (adjust as needed)
                            .clip(RoundedCornerShape(10.dp)) // Use RectangleShape for sharp corners if that's what you want
                            .shadow(
                                2.dp,
                                RectangleShape,
                                ambientColor = Color(0xFFC8A2C8)
                            ) // Adjust shadow shape
                            .background(Color.White) // Still provide a background if needed
                            .padding(10.dp), // Remove internal padding if you want it to fill the entire height
                        contentScale = ContentScale.Fit // 🛑 This is the key: Scale to fill width, crop height
                    )
                    Spacer(Modifier.height(16.dp))
                }

                // 3. Login Card/Form Area
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(50.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Sign In to Access",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                        )
                        Spacer(Modifier.height(20.dp))

                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = { phoneNumber = it },
                            label = { Text("Mobile Number") },
                            leadingIcon = {
                                Icon(
                                    Icons.Filled.Phone,
                                    contentDescription = "Phone Icon"
                                )
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(24.dp))

                        // 4. Custom Button with Loading State
                        Button(
                            onClick = {
                                val activityNonNull = activity ?: return@Button
                                if (phoneNumber.isNotBlank()) viewModel.startPhoneAuth(
                                    "+91$phoneNumber",
                                    activityNonNull
                                )
                            },
                            enabled = sendState !is AuthResult.Loading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC79E0B)) // Medium Purple
                        ) {
                            AnimatedVisibility(
                                visible = sendState is AuthResult.Loading,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.dp
                                )
                            }
                            AnimatedVisibility(
                                visible = sendState !is AuthResult.Loading,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                Text(
                                    "Continue with OTP",
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // 5. Error & Navigation Handling (Simplified for UI)
                        when (val state = sendState) {
                            is AuthResult.Sent -> {
                                LaunchedEffect(state) {
                                    navController.navigate(Screen.OtpVerify.route)
                                }
                            }

                            is AuthResult.Error -> {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    state.message ?: "Authentication Failed",
                                    color = Color.Red,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            else -> {}
                        }
                    }
                }

                // 6. Footer/T&C Text
                Text(
                    text = buildAnnotatedString {
                        append("By continuing, you agree to our ")
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF6A1B9A)
                            )
                        ) {
                            append("Terms & Privacy Policy")
                        }
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}
