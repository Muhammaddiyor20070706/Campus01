package com.example.campus.presentation

import android.widget.Toast
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.campus.Data.AppDatabase
import com.example.campus.Data.LoginViewModel
import com.example.campus.Data.RetrofitClient
import com.example.campus.Data.TokenManager
import com.example.campus.Data.UserModel
import com.example.campus.R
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
    val tokenManager = remember { TokenManager(localContext) }
    val authService = remember { RetrofitClient.getAuthService() }
    val apiService = remember { RetrofitClient.getHemisApiService(tokenManager) }
    val userDao = remember { db.userDao() }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val TopAppBarState = rememberTopAppBarState()
    val isLogin = currentDestination?.hasRoute<Screen.Login>() == true
    val isAriza = currentDestination?.hasRoute<Screen.Ariza>() == true
    val textForToast= stringResource(R.string.you_are_in)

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
            containerColor = Color.Transparent,
            topBar = {
                if(!isAriza && !isLogin){
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                stringResource(R.string.scholar_flow),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        },
                        modifier = Modifier,
                        navigationIcon = {
                            Image(
                                painter = painterResource(
                                    R.drawable.photo_2026_03_07_23_31_02),
                                null,
                                modifier = Modifier
                                    .size(45.dp)
                                    .clip(CircleShape)
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = {
                                    navController.navigate(Screen.Parametrlar)
                                }//handle account
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        },
                        expandedHeight = TopAppBarDefaults.TopAppBarExpandedHeight,
                        windowInsets = TopAppBarDefaults.windowInsets,
                        scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(TopAppBarState),
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )

                }
            }
        ) { paddingValues ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                NavHost(
                    navController = navController,
                    modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
                    startDestination = if (users.isEmpty()){
                        Screen.Login
                    }else{
                        Screen.Home
                    },
                    enterTransition = { 
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(500)
                        ) + fadeIn(animationSpec = tween(500))
                    },
                    exitTransition = { 
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(500)
                        ) + fadeOut(animationSpec = tween(500))
                    },
                    popEnterTransition = { 
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(500)
                        ) + fadeIn(animationSpec = tween(500))
                    },
                    popExitTransition = { 
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(500)
                        ) + fadeOut(animationSpec = tween(500))
                    }
                ) {

                    composable<Screen.Login> {
                        LoginScreen(
                            onLoginSuccess = { user ->
                                loggedInUser = user
                                navController.navigate(Screen.Home) {
                                    popUpTo(Screen.Login) { inclusive = true }
                                }
                            },
                            viewModel= remember { 
                                LoginViewModel(tokenManager, apiService, authService, userDao)
                            }
                        )
                    }
                    composable<Screen.Home> {
                        loggedInUser?.let { user ->
                            HomeScreen(
                                user = user,
                                apiService = apiService,
                                onSettings = { navController.navigate(Screen.Parametrlar) },
                                onNavigateToAriza = { navController.navigate(Screen.Ariza) },
                                onNavigateToLessons = { navController.navigate(Screen.Lessons) },
                                onNavigateToStatus = { navController.navigate(Screen.Status) }
                            )
                        }
                    }
                    composable<Screen.Ariza> {
                        loggedInUser?.let { user ->
                            ArizaScreen(
                                onBack = { navController.popBackStack() },
                                User = user
                            )
                        }
                    }
                    composable<Screen.Parametrlar> {
                        loggedInUser?.let { user ->
                            ParametrlarScreen(user = user)
                        }
                    }
                    composable<Screen.LibsAriza> {
                        LibsAriza()
                    }
                    composable<Screen.Lessons> {
                        LessonsScreen()
                    }
                    composable<Screen.Status> {
                        loggedInUser?.let { user ->
                            StatusScreen(userdata = user)
                        }
                    }
                }

                // Floating Bottom Bar as an overlay
                AnimatedVisibility(
                    visible = !isLogin,
                    enter = fadeIn(tween(600))
                            + slideInVertically(tween(600)) { it },
                    exit = fadeOut(tween(600))
                            + slideOutVertically(tween(600)) { it },
                    modifier = Modifier.align(Alignment.BottomCenter)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .wrapContentSize()
                                .clip(RoundedCornerShape(32.dp))
                                .background(
                                    MaterialTheme.colorScheme
                                        .surface.copy(alpha = 0.4f)
                                )
                                .border(
                                    1.dp,
                                    Brush.verticalGradient(
                                        listOf(
                                            MaterialTheme.colorScheme
                                                .onSurface.copy(alpha = 0.15f), Color.Transparent
                                        )
                                    ),
                                    RoundedCornerShape(32.dp)
                                )
                        ) {
                            // Background blur layer (simulated)
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .blur(20.dp)
                                    .background(
                                        MaterialTheme.colorScheme
                                            .surface.copy(alpha = 0.1f)
                                    )
                            )
                            
                            val navItems = listOf(
                                Screen.Home::class,
                                Screen.Lessons::class,
                                Screen.Ariza::class,
                                Screen.Status::class,
                                Screen.Parametrlar::class
                            )
                            
                            val selectedIndex = navItems.indexOfFirst { 
                                currentDestination?.hasRoute(it) == true 
                            }
                            
                            val itemWidth = 64.dp
                            val spacing = 8.dp
                            
                            val indicatorOffset by animateDpAsState(
                                targetValue = if (selectedIndex != -1) {
                                    (selectedIndex * (itemWidth.value + spacing.value)).dp + 12.dp
                                } else 0.dp,
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioLowBouncy,
                                    stiffness = Spring.StiffnessLow
                                )
                            )

                            // Sliding Indicator
                            if (selectedIndex != -1) {
                                Box(
                                    modifier = Modifier
                                        .padding(vertical = 4.dp)
                                        .offset(x = indicatorOffset)
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (selectedIndex == 2) MaterialTheme
                                                .colorScheme.primary.copy(alpha = 0.15f)
                                            else MaterialTheme.colorScheme.primaryContainer
                                                .copy(alpha = 0.7f)
                                        )
                                )
                            }

                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(spacing),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.width(itemWidth),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FloatingNavItem(
                                        icon = Icons.Default.Home,
                                        isSelected = selectedIndex == 0,
                                        onClick = {

                                            if (currentDestination!= Screen.Home){

                                                navController.navigate(Screen.Home)
                                            }else{
                                                Toast.makeText(
                                                    localContext,
                                                    textForToast,
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                    )
                                }
                                Box(
                                    modifier = Modifier.width(itemWidth),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FloatingNavItem(
                                        icon = Icons.Default.Laptop,
                                        isSelected = selectedIndex == 1,
                                        onClick = {
                                            if (currentDestination != Screen.Lessons){
                                                navController.navigate(Screen.Lessons)
                                            }else{
                                                Toast.makeText(
                                                    localContext,
                                                    textForToast,
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                    )
                                }
                                
                                val fabScale by animateFloatAsState(
                                    targetValue = if (selectedIndex == 2) 1.1f else 1f,
                                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                                )
                                
                                Box(
                                    modifier = Modifier.width(itemWidth),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FloatingActionButton(
                                        onClick = {
                                            if (currentDestination != Screen.Ariza) {
                                                navController.navigate(Screen.Ariza)
                                            }else{
                                                Toast.makeText(localContext,
                                                    textForToast,
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        },
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                        shape = CircleShape,
                                        elevation = FloatingActionButtonDefaults.elevation(0.dp),
                                        modifier = Modifier
                                            .size(48.dp)
                                            .graphicsLayer {
                                                scaleX = fabScale
                                                scaleY = fabScale
                                            }
                                    ) {
                                        Icon(Icons.Default.Add, null)
                                    }
                                }


                                Box(
                                    modifier = Modifier.width(itemWidth),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FloatingNavItem(
                                        icon = Icons.Default.QueryStats,
                                        isSelected = selectedIndex == 3,
                                        onClick = {
                                            if (currentDestination!= Screen.Status) {
                                                navController.navigate(Screen.Status)
                                            }else{
                                                Toast.makeText(localContext,textForToast,Toast.LENGTH_SHORT).show()
                                            }
                                        }

                                    )
                                }
                                Box(modifier = Modifier.width(itemWidth), contentAlignment = Alignment.Center) {
                                    FloatingNavItem(
                                        icon = Icons.Default.AccountCircle,
                                        isSelected = selectedIndex == 4,
                                        onClick = {
                                            if (currentDestination!= Screen.Parametrlar) {
                                                navController.navigate(Screen.Parametrlar)
                                            }else{
                                                Toast.makeText(localContext,textForToast, Toast.LENGTH_SHORT).show()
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
    }
}

@Composable
fun FloatingNavItem(
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Animate size when selected
    val size by animateDpAsState(
        targetValue = if (isSelected) 56.dp else 48.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    val scale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.85f
            isSelected -> 1.1f
            else -> 1.0f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy)
    )

    // Animate colors
    val iconColor by animateColorAsState(
        targetValue = if (isSelected)
            MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurfaceVariant
    )

    Box(
        modifier = Modifier
            .size(size)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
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
