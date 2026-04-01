package com.example.campus.presentation

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus.Data.AppDatabase
import com.example.campus.Data.UserModel
import com.example.campus.R
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.launch

@Preview
@Composable
private fun Preview() {
    LoginScreen {}
}
@Composable
fun LoginScreen(onLoginSuccess: (user: UserModel) -> Unit) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val darkBlue = Color(0xFF13234F)
    val inputContainerColor = Color(0xFF2D3B64)
    
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val roomDatabase = AppDatabase.getDatabase(context,
        "campus_database".toByteArray()
    )
    val userDao = roomDatabase.userDao()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBlue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo / Profile Image
            Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.1f),
                border = androidx.compose.foundation.BorderStroke(2.dp, Color.White.copy(alpha = 0.2f))
            ) {
                Image(
                    painter = painterResource(R.drawable.photo_2026_03_07_23_31_02),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(8.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Xush kelibsiz",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    fontSize = 32.sp
                ),
                color = Color.White
            )
            
            Text(
                text = "Tizimga kirish uchun ma'lumotlarni kiriting",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.7f),
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Login Field - Styled to match CustomTextField from ArizaScreen
            CustomLoginField(
                value = login,
                onValueChange = { login = it },
                placeholder = "Login (T1234567)",
                icon = Icons.Default.Person,
                containerColor = inputContainerColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password Field - Styled to match CustomTextField from ArizaScreen
            CustomLoginField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Parol",
                icon = Icons.Default.Lock,
                isPassword = true,
                passwordVisible = passwordVisible,
                onTogglePassword = { passwordVisible = !passwordVisible },
                containerColor = inputContainerColor
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Login Button - Matches the "Send Request" button style from ArizaScreen but in white
            Button(
                onClick = {
                    val db = Firebase.firestore
                    db.collection("Users")
                        .get()
                        .addOnSuccessListener { result ->
                            for (document in result) {
                                if (document.data["Login"].toString() == login &&
                                    document.data["password"].toString() == password
                                ) {
                                    val user = UserModel(
                                        FullName = document.data["FullName"].toString(),
                                        Fakultet = document.data["Fakultet"].toString(),
                                        Guruh = document.data["Guruh"].toString(),
                                        Qavat = document.data["Qavat"].toString(),
                                        Xona = document.data["Xona"].toString(),
                                        password = document.data["password"].toString(),
                                        Login = document.data["Login"].toString(),
                                        AccesLevel = document.data["AccesLevel"].toString().toInt())

                                    scope.launch {
                                        Toast.makeText(context,
                                            "Xush kelibsiz ${user.FullName}",
                                            Toast.LENGTH_LONG).show()
                                        userDao.insertUser(user)
                                        onLoginSuccess(
                                            user
                                        )
                                    }

                                }else{
                                    Toast.makeText(context,
                                        "Login yoki parol xato",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }


                                }
                            }
                        .addOnFailureListener {
                            scope.launch {
                                Toast.makeText(context, "Xatolik $it",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = darkBlue
                ),
                enabled = login.isNotEmpty() && password.isNotEmpty()
            ) {
                Text(
                    text = "Kirish",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = { /* Handle help */ }) {
                Text(
                    text = "Parolni unutdingizmi?",
                    color = Color.White.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = FontFamily.Serif
                )
            }
        }
    }
}

@Composable
fun CustomLoginField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: Color,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: () -> Unit = {}
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = Color.White.copy(alpha = 0.4f),
                fontFamily = FontFamily.Serif
            )
        },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(20.dp)
            )
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = onTogglePassword) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.6f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        } else null,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(20.dp),
        visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else KeyboardType.Text),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = containerColor,
            unfocusedContainerColor = containerColor,
            disabledContainerColor = containerColor,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        singleLine = true
    )
}
