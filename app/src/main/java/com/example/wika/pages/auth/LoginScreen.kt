package com.example.wika.pages.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wika.R
import com.example.wika.common.AppTextField
import com.example.wika.router.RouterName
import com.example.wika.utils.ValidatorApp

@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isVisible by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    fun validateEmail(value: String): String? = when {
        value.isBlank() -> "Email cannot be empty"
        !ValidatorApp.isEmailValid(value) -> "Invalid email format"
        else -> null
    }

    fun validatePassword(value: String): String? = when {
        value.isBlank() -> "Password cannot be empty"
        !ValidatorApp.isPasswordValid(value) -> "Password must be at least 6 characters"
        else -> null
    }

    fun validateForm(): Boolean {
        emailError = validateEmail(email)
        passwordError = validatePassword(password)
        return emailError == null && passwordError == null
    }
    Column(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                painter = painterResource(R.drawable.back),
                contentDescription = "Back",
                tint = Color.Unspecified
            )
            Text(
                modifier = Modifier.clickable {
                    navController.navigate(RouterName.SIGN_UP)
                },
                text = "Sign Up",
                color = Color(0xFF0CA8B9),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "WikaEX Login",
            fontSize = 24.sp,
            color = Color.White,
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row {
            Text(
                text = "Email",
                fontSize = 13.sp,
                color = Color.White,
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "*",
                fontSize = 13.sp,
                color = Color.Red,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        AppTextField(
            value = email,
            onChange = {
                email = it
                emailError = validateEmail(it)
            },
            error = emailError,
            placeholder = "Enter your email"
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row {
            Text(
                text = "Password",
                fontSize = 13.sp,
                color = Color.White,
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "*",
                fontSize = 13.sp,
                color = Color.Red,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        AppTextField(
            value = password,
            onChange = {
                password = it
                passwordError = validatePassword(it)
            },
            error = passwordError,
            placeholder = "Enter your password",
            isPassword = true,
            isVisile = isVisible,
            onToggle = { isVisible = !isVisible }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Forgot Password?",
                color = Color.White,
                modifier = Modifier.clickable {

                }
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(

            onClick = {
                if (validateForm()) {
                    navController.navigate(RouterName.HOME){
//                        popUpTo(RouterName.LOGIN) { inclusive = true }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0CA8B9)
            )
        ) {
            Text(text = "Login", color = Color.White)
        }
    }
}