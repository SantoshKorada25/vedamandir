package com.santosh.vedamandir.data.auth

import android.app.Activity
import android.app.Application
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val application: Application
) {
    fun sendOtp(phoneNumber: String, activity: Activity, callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks){
        val Options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(Options)
    }

    suspend fun verifyOtp(verificationId:String, code:String):AuthResult {
        return try {
            val credential = PhoneAuthProvider.getCredential(verificationId,code)
            val result = auth.signInWithCredential(credential).await()
            val uid = result.user?.uid ?: ""
            if (uid.isNotBlank()) AuthResult.Success(uid) else AuthResult.Error("No user id")
        }
        catch (e:Exception){
            AuthResult.Error(e.message)
        }

    }

    fun signOut(){
        auth.signOut()
    }

}