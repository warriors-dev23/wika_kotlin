package com.example.wika.utils

object ValidatorApp {
    fun isEmailValid(email: String): Boolean {
       return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    fun isPasswordValid(pass: String): Boolean {
        return pass.length >= 6
    }
}