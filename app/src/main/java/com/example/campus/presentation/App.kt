package com.example.campus.presentation

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Laptop
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.campus.Data.AppDatabase
import com.example.campus.Data.UserModel
import com.example.campus.R
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {
    @Serializable
    data object Login : Screen
    @Serializable
    data object Home : Screen
    @Serializable
    data object Ariza : Screen
    @Serializable
    data object Parametrlar : Screen
    @Serializable
    data object LibsAriza : Screen
    @Serializable
    data object Lessons : Screen
    @Serializable
    data object Status : Screen
}

@Preview
@Composable
private fun Preview() {
    App()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val localContext= LocalContext.current
    val db = remember {
        AppDatabase.getDatabase(
            context = localContext
        )
    }
    val users by db.userDao().getAllUsers().collectAsState(emptyList())


    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Shared user state
    var loggedInUser by remember { 
        mutableStateOf<UserModel?>(null) 
    }

    LaunchedEffect(users) {
        if (users.isNotEmpty() && loggedInUser == null) {
            loggedInUser = users.first()
        }
    }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold(
            topBar = {
                if(currentDestination!=Screen.Ariza){
                    CenterAlignedTopAppBar(
                        title = {
                            Text("Schooler flow")
                        },
                        modifier = Modifier,
                        navigationIcon = {
                            Icon(
                                painter = painterResource(R.drawable.photo_2026_03_07_23_31_02),
                                null,
                                modifier = Modifier
                                    .size(45.dp)
                                    .clip(CircleShape)
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = {}//handle account
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    null
                                )
                            }
                        },
                        expandedHeight = TopAppBarDefaults.MediumFlexibleAppBarWithoutSubtitleExpandedHeight,
                        windowInsets = TopAppBarDefaults.windowInsets,
                        scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
                    )

                }
            },
            bottomBar = {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                // Don't show on Login screen
                val isLogin = currentDestination?.hasRoute<Screen.Login>() == true

                if (!isLogin) {
                    Box(
                        modifier = Modifier.background(Color.Transparent)
                            .fillMaxWidth()
                            .padding(bottom = 18.dp), // Height from the bottom of the screen
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            modifier = Modifier.wrapContentSize(),
                            shape = RoundedCornerShape(32.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            tonalElevation = 8.dp,
                            shadowElevation = 12.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                FloatingNavItem(
                                    icon = Icons.Default.Home,
                                    isSelected = currentDestination?.hasRoute<Screen.Home>() == true,
                                    onClick = { navController.navigate(Screen.Home) }
                                )
                                FloatingNavItem(
                                    icon = Icons.Default.Laptop,
                                    isSelected = currentDestination?.hasRoute<Screen.Lessons>() == true,
                                    onClick = { navController.navigate(Screen.Lessons) }
                                )
                                FloatingNavItem(
                                    icon = Icons.Default.QueryStats,
                                    isSelected = currentDestination?.hasRoute<Screen.Status>() == true,
                                    onClick = { navController.navigate(Screen.Status) }
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    VerticalDivider(
                                        modifier = Modifier
                                            .height(32.dp)
                                            .padding(horizontal = 8.dp),
                                        color = MaterialTheme.colorScheme.outlineVariant
                                    )
                                    FloatingActionButton(
                                        onClick = { navController.navigate(Screen.Ariza) },
                                        containerColor = Color(0xFF13234F),
                                        contentColor = Color.White,
                                        shape = CircleShape,
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Icon(Icons.Default.Add, null)
                                    }
                                }

                            }
                        }
                    }
                }
            }


        ) { paddingValues ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                NavHost(
                    navController = navController,
                    startDestination = if (users.isEmpty()){
                        Screen.Login
                    }else{
                        Screen.Home
                    }
                ) {
                    composable<Screen.Login> {
                        LoginScreen(
                            onLoginSuccess = { user ->
                                loggedInUser = user
                                navController.navigate(Screen.Home) {
                                    popUpTo(Screen.Login) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable<Screen.Home> {
                        loggedInUser?.let { user ->
                            HomeScreen(
                                user = user,
                                onSettings = { navController.navigate(Screen.Parametrlar) },
                                onNavigateToAriza = { navController.navigate(Screen.Ariza) },
                                onNavigateToLessons = { navController.navigate(Screen.Lessons) },
                                onNavigateToStatus = { navController.navigate(Screen.Status) }
                            )
                        }
                    }
                    composable<Screen.Lessons> {
                        LessonsScreen(
                            onBack = { navController.popBackStack() },
                            onNavigateToHome = {
                                navController.navigate(Screen.Home) {
                                    popUpTo(Screen.Home) { inclusive = true }
                                }
                            },
                            onNavigateToStatus = {
                                navController.navigate(Screen.Status) {
                                    popUpTo(Screen.Home)
                                }
                            },
                            onNavigateToProfile = {
                                navController.navigate(Screen.Parametrlar) {
                                    popUpTo(Screen.Home)
                                }
                            }
                        )
                    }
                    composable<Screen.Status> {
                        StatusScreen(
                            onBack = { navController.popBackStack() },
                            onNavigateToHome = {
                                navController.navigate(Screen.Home) {
                                    popUpTo(Screen.Home) { inclusive = true }
                                }
                            },
                            onNavigateToLessons = {
                                navController.navigate(Screen.Lessons) {
                                    popUpTo(Screen.Home)
                                }
                            },
                            onNavigateToProfile = {
                                navController.navigate(Screen.Parametrlar) {
                                    popUpTo(Screen.Home)
                                }
                            }
                        )
                    }
                    composable<Screen.Ariza> {
                        loggedInUser?.let { user ->

                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                ArizaScreen(
                                    User = user,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                    composable<Screen.LibsAriza> {
                        LibsAriza()
                    }
                    composable<Screen.Parametrlar> {
                        loggedInUser?.let { user ->
                            ParametrlarScreen(
                                user = user,
                                onBack = { navController.popBackStack() },
                                onLogout = {
                                    val scope = MainScope()
                                    scope.launch {
                                        db.userDao().deleteUser(user)
                                        loggedInUser = null
                                        navController.navigate(Screen.Login) {
                                            popUpTo(0)
                                        }
                                    }
                                },
                                onNavigateToHome = {
                                    navController.navigate(Screen.Home) {
                                        popUpTo(Screen.Home) { inclusive = true }
                                    }
                                },
                                onNavigateToLessons = {
                                    navController.navigate(Screen.Lessons) {
                                        popUpTo(Screen.Home)
                                    }
                                },
                                onNavigateToStatus = {
                                    navController.navigate(Screen.Status) {
                                        popUpTo(Screen.Home)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun FloatingNavItem(
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    // Animate size when selected
    val size by animateDpAsState(
        targetValue = if (isSelected) 56.dp else 48.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    // Animate colors
    val containerColor by animateColorAsState(
        targetValue = if (isSelected)
            MaterialTheme.colorScheme.primaryContainer
        else Color.Transparent
    )
    val iconColor by animateColorAsState(
        targetValue = if (isSelected)
            MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurfaceVariant
    )

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(containerColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )
    }
}
