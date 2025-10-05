package com.santosh.vedamandir.presentation.nav.Screens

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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.santosh.vedamandir.presentation.nav.auth.AuthViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.hilt.navigation.compose.hiltViewModel
import com.santosh.vedamandir.R
import com.santosh.vedamandir.data.auth.AuthResult
import com.santosh.vedamandir.presentation.nav.Screen



@Composable
fun OtpVerifyScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel(LocalContext.current as ComponentActivity) // Use hiltViewModel in your real app
) {
    val context = LocalContext.current
    var code by rememberSaveable { mutableStateOf("") }
    val verifyState by viewModel.verifyState.collectAsState()

    // 🛑 Start: Layered Box structure for background image
    Box(modifier = Modifier.fillMaxSize()) {

        // 1. Full-Screen Background Image with Low Alpha (Watermark Effect)
        Image(
            painter = painterResource(id = R.drawable.venkateswara),
            contentDescription = "Background pattern or theme image",
            modifier = Modifier
                .matchParentSize()
                .alpha(0.15f), // Matching low visibility
            contentScale = ContentScale.Crop
        )

        // 2. Surface for content (placed on top of the image)
        Surface(
            modifier = Modifier.matchParentSize(),
            color = Color(0xFFF0F0FF).copy(alpha = 0.8f) // Matching subtle tint
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp, vertical = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // 3. LOGO Banner (Matching Login Screen's Banner Style)
                Image(
                    painter = painterResource(id = R.drawable.vedamandir_logo),
                    contentDescription = "VedaMandir Logo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .clip(RectangleShape)
                        .shadow(2.dp, RectangleShape, ambientColor = Color(0xFFC8A2C8))
                        .background(Color.White)
                        .padding(0.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(16.dp))

                // 4. Verification Card/Form Area (Matching Card Style)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(50.dp), // Matching large rounded corners
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Enter OTP",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
                        )
                        Spacer(Modifier.height(8.dp))
                        // Optional: Add a helper text to remind the user where the code was sent
                        Text(
                            text = "A 6-digit code has been sent to your mobile.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                        Spacer(Modifier.height(20.dp))

                        // OTP Input Field
                        OutlinedTextField(
                            value = code,
                            onValueChange = { if (it.length <= 6) code = it }, // Limit input to 6 digits
                            label = { Text("6-digit code") },
                            leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "OTP Icon") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(24.dp))

                        // 5. Verify Button with Integrated Loading State
                        Button(
                            onClick = { viewModel.verifyOtp(code) },
                            enabled = verifyState !is AuthResult.Loading && code.length == 6, // Enable only when code is 6 digits
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B1FA2)) // Matching accent color
                        ) {
                            AnimatedVisibility(
                                visible = verifyState is AuthResult.Loading,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.run { size(24.dp) },
                                    strokeWidth = 2.dp
                                )
                            }
                            AnimatedVisibility(
                                visible = verifyState !is AuthResult.Loading,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                Text(
                                    "Verify OTP",
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                        }

                        // 6. Resend Option (Good UX practice)
                        TextButton(onClick = { /* TODO: Resend OTP Logic */ }, modifier = Modifier.padding(top = 8.dp)) {
                            Text(
                                "Resend OTP",
                                color = Color(0xFF6A1B9A), // Deep Purple accent
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        // 7. Status Handling
                        when (val state = verifyState) {
                            is AuthResult.Success -> {
                                LaunchedEffect(state) {
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(Screen.Login.route) { inclusive = true }
                                    }
                                }
                            }
                            is AuthResult.Error -> {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    state.message ?: "Verification failed",
                                    color = Color.Red,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            else -> {}
                        }
                    }
                }

                // 8. Footer/T&C Text (Matching Login Screen)
                Text(
                    text = buildAnnotatedString {
                        append("Having trouble? Contact ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = Color(0xFF6A1B9A))) {
                            append("Support")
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



