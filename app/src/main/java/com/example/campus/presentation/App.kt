package com.example.campus.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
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
import androidx.compose.ui.unit.dp
import com.example.campus.Data.UserModel
import com.example.myapplication.LoginScreen

val Orange = Color(0xFFFF9800)

@Composable
fun App(
    userdata: UserModel= UserModel(
        FullName = "",
        Fakultet = "",
        Guruh = "",
        Qavat = "",
        Xona = "",
        password = "",
        Login = "",
        AccesLevel = 0
    )
) {
    var isAdmin by rememberSaveable{mutableStateOf(false)}
    var isQavatSardori by rememberSaveable{mutableStateOf(false)}
    var dark by rememberSaveable{mutableStateOf(false)}
    AppTheme(darkTheme = dark) {
        var currentScreen by rememberSaveable { mutableStateOf(Screen.Login) }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                bottomBar = {
                    AnimatedVisibility(
                        visible = currentScreen != Screen.Ariza && currentScreen != Screen.Login,
                        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
                    ) {
                        BottomNavigationBar(
                            currentScreen = currentScreen,
                            onScreenSelected = { currentScreen = it }
                        )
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
                        val User = UserModel(
                            FullName = "",
                            Fakultet = "",
                            Guruh = "",
                            Qavat = "",
                            Xona = "",
                            password = "",
                            Login = "",
                            AccesLevel = 0
                        )
                        when (screen) {
                            Screen.Login -> LoginScreen(
                                onLoginSuccess = {user ->
                                    when (user.AccesLevel) {
                                        2 -> {
                                            isQavatSardori = !isQavatSardori
                                            currentScreen = Screen.Asosi
                                            isAdmin = false
                                        }
                                        3 -> {
                                            currentScreen = Screen.Asosi
                                            isAdmin = !isAdmin
                                        }
                                        1-> {
                                            isAdmin = false
                                            isQavatSardori=false
                                        }
                                    }
                                }
                            )

                            Screen.Asosi -> HomeScreen()
                            Screen.Ariza -> ArizaScreen(
                                User = User,
                                onBack = { currentScreen = Screen.Asosi }
                            )
                            Screen.LibsAriza -> LibsAriza()
                            Screen.Parametrlar -> ParametrlarScreen(
                                darktheme = { it ->
                                    dark = it
                                },
                                checked = dark
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class Screen {
    Login, Asosi, Ariza, Parametrlar,LibsAriza
}

@Composable
fun BottomNavigationBar(
    currentScreen: Screen,
    onScreenSelected: (Screen) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 8.dp,
        shadowElevation = 16.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp
        ) {
            NavigationBarItem(
                selected = currentScreen == Screen.Asosi,
                onClick = { onScreenSelected(Screen.Asosi) },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text("Asosiy") },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
            NavigationBarItem(
                selected = currentScreen == Screen.Ariza,
                onClick = { onScreenSelected(Screen.Ariza) },
                icon = { Icon(Icons.Default.Edit, contentDescription = "Ariza") },
                label = { Text("Ariza") },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
            NavigationBarItem(
                selected = currentScreen == Screen.Parametrlar,
                onClick = { onScreenSelected(Screen.Parametrlar) },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Parametrlar") },
                label = { Text("Parametrlar") },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
