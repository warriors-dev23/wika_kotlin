package com.example.wika.pages.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wika.R
import com.example.wika.common.AppTextField
import com.example.wika.router.RouterName
import com.example.wika.utils.ValidatorApp

@Composable
fun SignUpScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var isVisible by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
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

    fun validateConfirmPassword(value: String): String? = when {
        value.isBlank() -> "Confirm Password cannot be empty"
        value != password -> "Passwords do not match"
        else -> null
    }

    fun validateForm(): Boolean {
        emailError = validateEmail(email)
        passwordError = validatePassword(password)
        confirmPasswordError = validateConfirmPassword(confirmPassword)
        return emailError == null && passwordError == null && confirmPasswordError == null
    }
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                modifier = Modifier.clickable {
                    navController.popBackStack()
                },
                painter = painterResource(R.drawable.back),
                contentDescription = "Back",
                tint = Color.Unspecified
            )
            Text(
                modifier = Modifier.clickable {
                    navController.navigate(RouterName.LOGIN)
                },
                text = "Login",
                color = Color(0xFF0CA8B9),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "WikaEX Register",
            fontSize = 24.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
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
            placeholder = "Email"
        )
        Spacer(modifier = Modifier.height(20.dp))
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
            placeholder = "Password",
            isPassword = true,
            isVisile = isVisible,
            onToggle = { isVisible = !isVisible }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row {
            Text(
                text = "Confirm Password",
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
            value = confirmPassword,
            onChange = {
                confirmPassword = it
                confirmPasswordError = validateConfirmPassword(it)
            },
            error = confirmPasswordError,
            placeholder = "Confirm Password",
            isPassword = true,
            isVisile = isVisible,
            onToggle = { isVisible = !isVisible }
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
//                if (validateForm()) {
//                    navController.navigate(RouterName.HOME) {
//                        popUpTo(RouterName.LOGIN) {
//                            inclusive = true
//                        }
//                    }
//                }
                showBottomSheet = true

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0CA8B9)
            )
        ) {
            Text(text = "Sign Up", color = Color.White)
        }
        if (showBottomSheet) {
            BottomSheetExample(
                onDismiss = { showBottomSheet = false }
            )
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetExample(onDismiss: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        containerColor = Color(0xFF0B0E13),
        dragHandle = {
            BottomSheetDefaults.DragHandle(
                Modifier.padding(vertical = 0.dp),
                color = Color(0xFF2C2C2C),
                width = 68.dp,
                height = 4.dp
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TwoFactorAuthContent(
                onDismiss = onDismiss,
                onSubmit = { code ->
                    println("Mã OTP bạn vừa nhập là: $code")
                }
            )
        }
    }
}

@Composable
fun TwoFactorAuthContent(
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit
) {
    var otpCode by remember { mutableStateOf("") }
    val primaryColor = Color(0xFF0CA8B9)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 1.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "2FA Verification",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = onDismiss) {
                Icon(
                    painter = painterResource(R.drawable.vector),
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Enter the 6 digit code from your authentication app",
            color = Color.Gray,
            fontSize = 14.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))
        OtpInputField(
            otpText = otpCode,
            otpLength = 6,
            onOtpTextChange = { otpCode = it },
            primaryColor = primaryColor
        )

        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = { onSubmit(otpCode) },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor
            )
        ) {
            Text(
                text = "Login",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun OtpInputField(
    otpText: String,
    otpLength: Int = 6,
    onOtpTextChange: (String) -> Unit,
    primaryColor: Color
) {
    BasicTextField(
        value = otpText,
        onValueChange = {
            if (it.length <= otpLength && it.all { char -> char.isDigit() }) {
                onOtpTextChange(it)
            }
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        decorationBox = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                repeat(otpLength) { index ->
                    OtpCharView(
                        index = index,
                        text = otpText,
                        primaryColor = primaryColor
                    )
                }
            }
        }
    )
}

@Composable
private fun OtpCharView(
    index: Int,
    text: String,
    primaryColor: Color
) {
    val isFocused = text.length == index
    val char = when {
        index >= text.length -> ""
        else -> text[index].toString()
    }

    Box(
        modifier = Modifier
            .width(55.dp)
            .height(55.dp)
            .border(
                width = 1.dp,
                color = if (isFocused) primaryColor else Color(0xFF2C2C2C),
                shape = RoundedCornerShape(8.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = char,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}