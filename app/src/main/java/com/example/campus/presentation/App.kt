package com.example.campus.presentation

import android.content.res.Configuration
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.campus.R
import com.example.campus.data.AppDatabase
import com.example.campus.data.ArizaRepository
import com.example.campus.data.ArizaViewModel
import com.example.campus.data.LoginViewModel
import com.example.campus.data.HemisViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campus.data.RetrofitClient
import com.example.campus.data.TokenManager
import com.example.campus.data.UserModel
import kotlinx.coroutines.Dispatchers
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
    val hemisViewModel: HemisViewModel = viewModel(factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HemisViewModel(apiService) as T
        }
    })
    val userDao = remember { db.userDao() }
    val arizaRepository = remember { ArizaRepository(db.arizaDao()) }
    val arizaViewModel: ArizaViewModel = viewModel(factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ArizaViewModel(arizaRepository) as T
        }
    })

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isLogin = currentDestination?.hasRoute<Screen.Login>() == true
    val isAriza = currentDestination?.hasRoute<Screen.Ariza>() == true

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
            floatingActionButton = {
                if (!isLogin && !isAriza) {
                    FloatingActionButton(
                        onClick = { navController.navigate(Screen.Ariza) },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        shape = CircleShape,
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Ariza"
                        )
                    }
                }
            }
        ) { paddingValues ->
            val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

            if (isLandscape) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    // Vertical Navigation Rail matching the floating bar style
                    AnimatedVisibility(
                        visible = !isLogin && !isAriza,
                        enter = fadeIn(tween(600)) + slideInHorizontally(tween(600)) { -it },
                        exit = fadeOut(tween(600)) + slideOutHorizontally(tween(600)) { -it }
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(start = 16.dp, top = 16.dp, bottom = 16.dp, end = 8.dp),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            Box(
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(32.dp))
                                    .background(
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                                    )
                                    .border(
                                        1.dp,
                                        Brush.verticalGradient(
                                            listOf(
                                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.15f),
                                                Color.Transparent
                                            )
                                        ),
                                        RoundedCornerShape(32.dp)
                                    )
                                    .padding(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .matchParentSize()
                                        .blur(20.dp)
                                )

                                val navItems = listOf(
                                    Triple(Screen.Home, Icons.Default.Home, "Home"),
                                    Triple(Screen.Lessons, Icons.Default.Laptop, "Lessons"),
                                    Triple(Screen.Status, Icons.Default.QueryStats, "Status")
                                )

                                val selectedIndex = navItems.indexOfFirst {
                                    currentDestination?.hasRoute(it.first::class) == true
                                }

                                Column(
                                    modifier = Modifier.fillMaxHeight(),
                                    verticalArrangement = Arrangement.SpaceBetween,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(top = 8.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.photo_2026_03_07_23_31_02),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(CircleShape)
                                                .clickable {
                                                    if (currentDestination?.hasRoute<Screen.Home>() == false) {
                                                        navController.navigate(Screen.Home) {
                                                            popUpTo(Screen.Home) { inclusive = true }
                                                        }
                                                    }
                                                }
                                        )
                                    }

                                    Box(
                                        modifier = Modifier.weight(1f),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(
                                            modifier = Modifier.wrapContentSize(),
                                            verticalArrangement = Arrangement.Center,
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center
                                            ) {
                                                if (selectedIndex != -1) {
                                                    val itemHeight = 48.dp
                                                    val indicatorOffset by animateDpAsState(
                                                        targetValue = (selectedIndex * itemHeight.value).dp,
                                                        animationSpec = spring(
                                                            dampingRatio = Spring.DampingRatioLowBouncy,
                                                            stiffness = Spring.StiffnessLow
                                                        ),
                                                        label = "indicatorVerticalOffset"
                                                    )

                                                    Box(
                                                        modifier = Modifier
                                                            .align(Alignment.TopCenter)
                                                            .offset { IntOffset(0, indicatorOffset.roundToPx()) }
                                                            .size(width = 80.dp, height = itemHeight)
                                                            .clip(RoundedCornerShape(24.dp))
                                                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                                                    )
                                                }

                                                Column(
                                                    verticalArrangement = Arrangement.Center,
                                                    horizontalAlignment = Alignment.CenterHorizontally
                                                ) {
                                                    navItems.forEachIndexed { index, item ->
                                                        val isSelected = selectedIndex == index
                                                        FloatingAppItem(
                                                            isSelected = isSelected,
                                                            icon = item.second,
                                                            label = item.third,
                                                            onClick = {
                                                                if (loggedInUser == null) {
                                                                    navController.navigate(Screen.Login)
                                                                    navController.popBackStack()
                                                                } else {
                                                                    if (!isSelected) {
                                                                        navController.navigate(item.first) {
                                                                            popUpTo(Screen.Home) { saveState = true }
                                                                            launchSingleTop = true
                                                                            restoreState = true
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    IconButton(
                                        modifier = Modifier.size(32.dp).padding(bottom = 8.dp),
                                        onClick = {
                                            if (currentDestination?.hasRoute<Screen.Parametrlar>() == false){
                                                navController.navigate(Screen.Parametrlar){
                                                    popUpTo(Screen.Home){inclusive=true}
                                                }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AccountCircle,
                                            contentDescription = "Account",
                                            tint = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        NavHost(
                            navController = navController,
                            modifier = Modifier.fillMaxSize().padding(top = 16.dp),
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
                                        LoginViewModel(tokenManager, authService, userDao, apiService)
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
                                        onNavigateToStatus = { navController.navigate(Screen.Status) },
                                        onNavigateToLibs = { navController.navigate(Screen.LibsAriza) },
                                        hemisViewModel = hemisViewModel
                                    )
                                }
                            }
                            composable<Screen.Ariza> {
                                loggedInUser?.let { user ->
                                    ArizaScreen(
                                        onBack = { navController.popBackStack() },
                                        user = user,
                                        arizaViewModel = arizaViewModel
                                    )
                                }
                            }
                            composable<Screen.Parametrlar> {
                                val scope = rememberCoroutineScope()
                                loggedInUser?.let { user ->
                                    ParametrlarScreen(
                                        user = user,
                                        userDao = userDao,
                                        onLogout = {
                                            scope.launch(Dispatchers.IO) {
                                                userDao.deleteUser(user)
                                                tokenManager.clearToken()
                                            }
                                            loggedInUser = null
                                            navController.navigate(Screen.Login) {
                                                popUpTo(Screen.Home) { inclusive = true }
                                            }
                                        },
                                        onUserUpdated = { updatedUser ->
                                            loggedInUser = updatedUser
                                        }
                                    )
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
                                    StatusScreen(
                                        user = user,
                                        arizaViewModel = arizaViewModel,
                                        onNavigateToAriza = { navController.navigate(Screen.Ariza) }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    NavHost(
                        navController = navController,
                        modifier = Modifier.fillMaxSize().padding(top = 36.dp),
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
                                    LoginViewModel(tokenManager, authService, userDao, apiService)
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
                                    onNavigateToStatus = { navController.navigate(Screen.Status) },
                                    onNavigateToLibs = { navController.navigate(Screen.LibsAriza) },
                                    hemisViewModel = hemisViewModel
                                )
                            }
                        }
                        composable<Screen.Ariza> {
                            loggedInUser?.let { user ->
                                ArizaScreen(
                                    onBack = { navController.popBackStack() },
                                    user = user,
                                    arizaViewModel = arizaViewModel
                                )
                            }
                        }
                        composable<Screen.Parametrlar> {
                            val scope = rememberCoroutineScope()
                            loggedInUser?.let { user ->
                                ParametrlarScreen(
                                    user = user,
                                    userDao = userDao,
                                    onLogout = {
                                        scope.launch(Dispatchers.IO) {
                                            userDao.deleteUser(user)
                                            tokenManager.clearToken()
                                        }
                                        loggedInUser = null
                                        navController.navigate(Screen.Login) {
                                            popUpTo(Screen.Home) { inclusive = true }
                                        }
                                    },
                                    onUserUpdated = { updatedUser ->
                                        loggedInUser = updatedUser
                                    }
                                )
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
                                StatusScreen(
                                    user = user,
                                    arizaViewModel = arizaViewModel,
                                    onNavigateToAriza = { navController.navigate(Screen.Ariza) }
                                )
                            }
                        }
                    }

                    // Transparent Top Bar as an overlay
                    AnimatedVisibility(
                        visible = !isAriza && !isLogin,
                        enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { -it },
                        exit = fadeOut(tween(600)) + slideOutVertically(tween(600)) { -it },
                        modifier = Modifier.align(Alignment.TopCenter)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.clickable {
                                    if (currentDestination?.hasRoute<Screen.Home>() == false) {
                                        navController.navigate(Screen.Home) {
                                            popUpTo(Screen.Home) { inclusive = true }
                                        }
                                    }
                                }
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.photo_2026_03_07_23_31_02),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                )
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    stringResource(R.string.scholar_flow),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            IconButton(
                                modifier = Modifier.size(32.dp),
                                onClick = {
                                    if (currentDestination?.hasRoute<Screen.Parametrlar>() == false){
                                        navController.navigate(Screen.Parametrlar){
                                            popUpTo(Screen.Home){inclusive=true}
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    contentDescription = "Account",
                                    tint = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }

                    // Floating Bottom Bar as an overlay
                    AnimatedVisibility(
                        visible = !isLogin && !isAriza,
                        enter = fadeIn(tween(600))
                                + slideInVertically(tween(600)) { it },
                        exit = fadeOut(tween(600))
                                + slideOutVertically(tween(600)) { it },
                        modifier = Modifier.align(Alignment.BottomStart)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(bottom = 24.dp, start = 16.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Box(
                                modifier = Modifier
                                    .wrapContentSize()
                                    .clip(RoundedCornerShape(32.dp))
                                    .background(
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                                    )
                                    .border(
                                        1.dp,
                                        Brush.verticalGradient(
                                            listOf(
                                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.15f),
                                                Color.Transparent
                                            )
                                        ),
                                        RoundedCornerShape(32.dp)
                                    )
                                    .padding(6.dp)
                            ) {
                                // Background blur layer
                                Box(
                                    modifier = Modifier
                                        .matchParentSize()
                                        .blur(20.dp)
                                )

                                val navItems = listOf(
                                    Triple(Screen.Home, Icons.Default.Home, "Home"),
                                    Triple(Screen.Lessons, Icons.Default.Laptop, "Lessons"),
                                    Triple(Screen.Status, Icons.Default.QueryStats, "Status")
                                )

                                val selectedIndex = navItems.indexOfFirst {
                                    currentDestination?.hasRoute(it.first::class) == true
                                }

                                // Sliding Indicator
                                if (selectedIndex != -1) {
                                    val itemWidth = 80.dp
                                    val indicatorOffset by animateDpAsState(
                                        targetValue = (selectedIndex * itemWidth.value).dp,
                                        animationSpec = spring(
                                            dampingRatio = Spring.DampingRatioLowBouncy,
                                            stiffness = Spring.StiffnessLow
                                        ),
                                        label = "indicatorOffset"
                                    )

                                    Box(
                                        modifier = Modifier
                                            .offset { IntOffset(indicatorOffset.roundToPx(), 0) }
                                            .size(width = itemWidth, height = 48.dp)
                                            .clip(RoundedCornerShape(24.dp))
                                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                                    )
                                }

                                Row(
                                    modifier = Modifier.width(IntrinsicSize.Min),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    navItems.forEachIndexed { index, item ->
                                        val isSelected = selectedIndex == index
                                        FloatingAppItem(
                                            isSelected = isSelected,
                                            icon = item.second,
                                            label = item.third,
                                            onClick = {
                                                if (loggedInUser == null) {
                                                    navController.navigate(Screen.Login)
                                                    navController.popBackStack()
                                                } else {
                                                    if (!isSelected) {
                                                        navController.navigate(item.first) {
                                                            popUpTo(Screen.Home) { saveState = true }
                                                            launchSingleTop = true
                                                            restoreState = true
                                                        }
                                                    }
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
}

@Composable
private fun FloatingAppItem(
    isSelected: Boolean,
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        label = "contentColor"
    )

    Column(
        modifier = Modifier
            .size(width = 80.dp, height = 48.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = contentColor
        )
        AnimatedVisibility(visible = true) {
            Text(
                text = label,
                fontSize = 10.sp,
                color = contentColor
            )
        }
    }
}
