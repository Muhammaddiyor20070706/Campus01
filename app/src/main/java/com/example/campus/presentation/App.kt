package com.example.campus.presentation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus.Data.ArizaModel
import com.example.campus.Data.UserModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun Preview() {
    App()
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun App() {
    var isAdmin by rememberSaveable { mutableStateOf(false) }
    var isQavatSardori by rememberSaveable { mutableStateOf(false) }
    var dark by rememberSaveable { mutableStateOf(false) }
    
    AppTheme(darkTheme = dark) {
        var currentScreen by rememberSaveable { mutableStateOf(Screen.Asosi) }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                floatingActionButton = {
                    AnimatedVisibility(
                        visible = currentScreen == Screen.Asosi,
                        enter = fadeIn() + scaleIn(),
                        exit = fadeOut() + scaleOut()
                    ) {
                        ExtendedFloatingActionButton(
                            onClick = { currentScreen = Screen.Ariza },
                            containerColor = Color(0xFF13234F),
                            contentColor = Color.White,
                            shape = RoundedCornerShape(32.dp),
                            modifier = Modifier.padding(bottom = 16.dp, end = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "New Request",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            ) { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    AnimatedContent(
                        targetState = currentScreen,
                        transitionSpec = {
                            if (targetState.ordinal > initialState.ordinal) {
                                (slideInHorizontally { it } + fadeIn()).togetherWith(
                                    slideOutHorizontally { -it } + fadeOut())
                            } else {
                                (slideInHorizontally { -it } + fadeIn()).togetherWith(
                                    slideOutHorizontally { it } + fadeOut())
                            }.using(
                                SizeTransform(clip = false)
                            )
                        },
                        label = "screen_transition"
                    ) { screen ->
                        val userPlaceholder = UserModel(
                            FullName = "",
                            Fakultet = "",
                            Guruh = "",
                            Qavat = "",
                            Xona = "",
                            password = "",
                            Login = "",
                            AccesLevel = 0
                        )
                        // Removed val db = Firebase.firestore from here to avoid crash in Preview.
                        // Firebase services should not be accessed during composition in a Preview environment.
                        var Arizalarim = ArrayList<ArizaModel>()
                        when (screen) {
                            Screen.Login -> LoginScreen(
                                onLoginSuccess = { user ->
                                    val db = Firebase.firestore // Initialize db only when needed in the callback
                                    when (user.AccesLevel) {
                                        2 -> {
                                            isQavatSardori = !isQavatSardori
                                            currentScreen = Screen.Asosi
                                            isAdmin = false
                                            userPlaceholder.FullName = user.FullName
                                            userPlaceholder.Fakultet = user.Fakultet
                                            userPlaceholder.Guruh = user.Guruh
                                            userPlaceholder.Qavat = user.Qavat
                                            userPlaceholder.Xona = user.Xona
                                            userPlaceholder.password = user.password
                                            userPlaceholder.Login = user.Login
                                            userPlaceholder.AccesLevel = user.AccesLevel
                                            db.collection("Arizalar")
                                                .get()
                                                .addOnSuccessListener { result ->
                                                    for (document in result) {
                                                        if (document.data["Qavat"].toString()==user.Qavat){
                                                            Arizalarim.add(ArizaModel(
                                                                userLogin = user.Login,
                                                                Destination = document.data["Destination"].toString(),
                                                                Reason = document.data["Reason"].toString(),
                                                                Departure = document.data["Deperture"].toString(),
                                                                ReturnDate = document.data["ReturnDate"].toString(),
                                                                Contact = document.data["Contact"].toString(),
                                                                Time = document.data["Time"].toString(),
                                                                state = document.data["state"].toString()
                                                            ))
                                                        }
                                                    }
                                                }


                                        }
                                        3 ->{
                                            currentScreen = Screen.Asosi
                                            isAdmin = true
                                            userPlaceholder.FullName = user.FullName
                                            userPlaceholder.Fakultet = user.Fakultet
                                            userPlaceholder.Guruh = user.Guruh
                                            userPlaceholder.Qavat = user.Qavat
                                            userPlaceholder.Xona = user.Xona
                                            userPlaceholder.password = user.password
                                            userPlaceholder.Login = user.Login
                                            userPlaceholder.AccesLevel = user.AccesLevel

                                        }
                                        1 -> {
                                            currentScreen = Screen.Asosi
                                            isAdmin = false
                                            isQavatSardori = false
                                            userPlaceholder.FullName = user.FullName
                                            userPlaceholder.Fakultet = user.Fakultet
                                            userPlaceholder.Guruh = user.Guruh
                                            userPlaceholder.Qavat = user.Qavat
                                            userPlaceholder.Xona = user.Xona
                                            userPlaceholder.password = user.password
                                            userPlaceholder.Login = user.Login
                                            userPlaceholder.AccesLevel = user.AccesLevel
                                        }
                                    }
                                }
                            )

                            Screen.Asosi -> HomeScreen(
                                userPlaceholder,
                                onSettings = { currentScreen = Screen.Parametrlar },
                                Arizalarim = Arizalarim
                            )
                            Screen.Ariza -> ArizaScreen(
                                User = userPlaceholder,
                                onBack = { currentScreen = Screen.Asosi }
                            )
                            Screen.LibsAriza -> LibsAriza()
                            Screen.Parametrlar -> ParametrlarScreen(
                                darktheme = { dark = it },
                                checked = dark,
                                onBack = {currentScreen=Screen.Asosi}
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class Screen {
    Login, Asosi, Ariza, Parametrlar, LibsAriza
}
