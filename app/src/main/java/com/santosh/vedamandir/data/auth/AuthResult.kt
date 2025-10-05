package com.santosh.vedamandir.data.auth

sealed class AuthResult {
    object Loading : AuthResult()
    data class Sent(val verificationId: String) : AuthResult()
    data class Success(val uid: String) : AuthResult()
    data class Error(val message: String?) : AuthResult()
}
