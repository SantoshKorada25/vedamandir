package com.santosh.vedamandir.presentation.nav.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

open class AuthResult {
    data class Success(val uid: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
    object Loading : AuthResult()
    object Idle :AuthResult()
}

@HiltViewModel
class AuthViewModel @Inject constructor(private val auth: FirebaseAuth) : ViewModel() {
    private val _loginState = MutableStateFlow<AuthResult>(AuthResult.Idle)
    val loginState: StateFlow<AuthResult> = _loginState

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = AuthResult.Loading
            auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener { res -> _loginState.value = AuthResult.Success(res.user?.uid ?: "") }
                .addOnFailureListener { ex -> _loginState.value = AuthResult.Error(ex.localizedMessage ?: "Login failed") }
        }
    }

    fun createAccount(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = AuthResult.Loading
            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener { res -> _loginState.value = AuthResult.Success(res.user?.uid ?: "") }
                .addOnFailureListener { ex -> _loginState.value = AuthResult.Error(ex.localizedMessage ?: "Signup failed") }
        }
    }
}