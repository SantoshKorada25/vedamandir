package com.santosh.vedamandir.presentation.nav.auth

import android.app.Activity
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider
import com.santosh.vedamandir.data.auth.AuthRepository
import com.santosh.vedamandir.data.auth.AuthResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: AuthRepository,
    private val savedStateHandle: SavedStateHandle,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {

    private val _sendOtpState = MutableStateFlow<AuthResult?>(null)
    val sendOtpState = _sendOtpState.asStateFlow()

    private val _verifyState = MutableStateFlow<AuthResult?>(null)
    val verifyState = _verifyState.asStateFlow()

    // save latest verificationId
    var verificationId: String? = null

    fun startPhoneAuth(phoneNumber: String, activity: Activity) {
        _sendOtpState.value = AuthResult.Loading

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                // auto-retrieval or instant verification
                viewModelScope.launch {
                    _verifyState.value = AuthResult.Loading
                    try {
                        val res = repo.verifyOtp(credential.smsCode ?: "", credential.smsCode ?: "")
                        _verifyState.value = res
                    } catch (e: Exception) {
                        _verifyState.value = AuthResult.Error(e.message)
                    }
                }
            }

            override fun onVerificationFailed(e: FirebaseException) {
                _sendOtpState.value = AuthResult.Error(e.message)
            }

            override fun onCodeSent(verificationId: String, token: PhoneAuthProvider.ForceResendingToken) {
                this@AuthViewModel.verificationId = verificationId
                Log.d("AuthViewModel", "Code Sent: ID saved: $verificationId")
                _sendOtpState.value = AuthResult.Sent(verificationId)
            }
        }

        repo.sendOtp(phoneNumber, activity, callbacks)
    }

    fun verifyOtp(code: String) {
        val vvid = verificationId
        Log.d("AuthViewModel", "Verifying OTP: Retrieved ID: $vvid")
        val vid = verificationId ?: kotlin.run {
            _verifyState.value = AuthResult.Error("No verification id")
            return
        }
        viewModelScope.launch(ioDispatcher) {
            _verifyState.value = AuthResult.Loading
            val res = repo.verifyOtp(vid, code)
            _verifyState.value = res
        }
    }
}
