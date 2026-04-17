package com.example.wika.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.wika.R

@Composable
fun AppTextField(
    value: String,
    onChange: (String) -> Unit,
    error: String?,
    placeholder: String,
    isPassword: Boolean = false,
    isVisile: Boolean = false,
    onToggle: (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        isError = error != null,
        supportingText = {
            error?.let {
                Text(text = it, color = Color.Red)
            }
        },
        placeholder = {
            Text(text = placeholder)
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        singleLine = true,
        visualTransformation = if (isPassword && !isVisile) PasswordVisualTransformation() else
            VisualTransformation.None,
        trailingIcon = {
            if (isPassword) {
                IconButton(onClick = { onToggle?.invoke() }) {
                    Icon(
                        painter = painterResource(
                            if (isVisile) R.drawable.eye_visible
                            else R.drawable.eye_hidden
                        ),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                }
            }
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Black,
            unfocusedContainerColor = Color.Black,
            focusedIndicatorColor = Color(0xFF0CA8B9),
            unfocusedIndicatorColor = Color.Gray,
            errorContainerColor = Color.Black,
            cursorColor = Color.White,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            errorTextColor = Color.White
        )

    )
}