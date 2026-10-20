package com.example.campus.presentation

import android.content.res.Configuration
import androidx.compose.ui.platform.LocalConfiguration
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.nfc.Tag
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DoorSliding
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.Navigator
import androidx.navigation.compose.NavHost
import com.example.campus.data.UserModel
import com.example.campus.R
import com.example.campus.data.HemisViewModel
import com.example.campus.data.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Preview(showBackground = true,
    showSystemUi = true,
    uiMode = UI_MODE_NIGHT_YES,
    device = "id:pixel_10_pro_xl"
)
@Composable
private fun Preview() {
    // Preview
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    user: UserModel,
    onSettings: () -> Unit,
    onNavigateToAriza: () -> Unit = {},
    onNavigateToLessons: () -> Unit = {},
    onNavigateToStatus: () -> Unit = {},
    onNavigateToLibs: () -> Unit = {},
    currentScreen: NavDestination= NavDestination(
        navigatorName = "gff"
    ),
    hemisViewModel: HemisViewModel? = null
) {
    val primaryBlue = MaterialTheme.colorScheme.primary
    val accentTeal = MaterialTheme.colorScheme.tertiary
    val cardBg = MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
    val context = LocalContext.current
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    var visible by rememberSaveable { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            tween(800))
                + slideInVertically(tween(800)) { it / 4 }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(
                        R.string.welcome_user_caps,
                        user.fullName.split(" ")
                            .firstOrNull()?.uppercase() ?: stringResource(R.string.default_user)
                    ),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                        letterSpacing = 1.sp
                    )
                )
                Text(
                    text = stringResource(R.string.academic_studio),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 32.sp
                    )
                )
            }

            if (isLandscape) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Next Lesson Card
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(32.dp))
                                .background(cardBg)
                                .border(
                                    1.dp,
                                    Brush.verticalGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f),
                                            Color.Transparent
                                        )
                                    ),
                                    RoundedCornerShape(32.dp)
                                )
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = LocalIndication.current,
                                    enabled = true,
                                    onClickLabel ="" ,
                                    role = null,
                                    onClick = {onNavigateToLessons()}
                                )
                        ) {
                            Column {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(accentTeal.copy(alpha = 0.2f))
                                            .padding(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            stringResource(R.string.next_lesson),
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = accentTeal
                                            )
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        stringResource(R.string.algorithm_design),
                                        style = MaterialTheme.typography
                                            .titleLarge.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        stringResource(R.string.professor_name),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Default.AccessTime,
                                            null,
                                            tint = accentTeal,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            stringResource(R.string.lesson_time),
                                            style = MaterialTheme.typography
                                                .bodySmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.width(20.dp))
                                        Icon(
                                            Icons.Default.DoorSliding,
                                            null,
                                            tint = accentTeal,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            stringResource(R.string.room_number),
                                            style = MaterialTheme.typography
                                                .bodySmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(120.dp)
                                        .background(accentTeal.copy(alpha = 0.4f))
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        stringResource(R.string.campus_caps),
                                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.3f),
                                        style = MaterialTheme.typography.headlineLarge
                                            .copy(fontWeight = FontWeight.ExtraBold)
                                    )
                                }
                            }
                        }

                        // Yangi Ariza (Request) Card
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(24.dp))
                                .background(primaryBlue.copy(alpha = 0.85f))
                                .border(
                                    1.dp,
                                    Brush.verticalGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.4f),
                                            Color.Transparent
                                        )
                                    ),
                                    RoundedCornerShape(24.dp)
                                )
                                .clickable { onNavigateToAriza() }
                        ) {
                            Row(
                                modifier = Modifier.padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Description,
                                        null,
                                        tint = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(stringResource(R.string.new_request),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        style = MaterialTheme.typography.titleMedium
                                            .copy(fontWeight = FontWeight.Bold))
                                    Text(stringResource(R.string.request_desc),
                                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowForward,
                                    null, tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                }
            } else {
                // Next Lesson Card
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(32.dp))
                            .background(cardBg)
                            .border(
                                1.dp,
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f),
                                        Color.Transparent
                                    )
                                ),
                                RoundedCornerShape(32.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = LocalIndication.current,
                                enabled = true,
                                onClickLabel ="" ,
                                role = null,
                                onClick = {onNavigateToLessons()}
                            )
                    ) {
                        Column {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(accentTeal.copy(alpha = 0.2f))
                                        .padding(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        stringResource(R.string.next_lesson),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = accentTeal
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    stringResource(R.string.algorithm_design),
                                    style = MaterialTheme.typography
                                        .titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    stringResource(R.string.professor_name),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.AccessTime,
                                        null,
                                        tint = accentTeal,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        stringResource(R.string.lesson_time),
                                        style = MaterialTheme.typography
                                            .bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.width(20.dp))
                                    Icon(
                                        Icons.Default.DoorSliding,
                                        null,
                                        tint = accentTeal,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        stringResource(R.string.room_number),
                                        style = MaterialTheme.typography
                                            .bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp)
                                    .background(accentTeal.copy(alpha = 0.4f))
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    stringResource(R.string.campus_caps),
                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.3f),
                                    style = MaterialTheme.typography.headlineLarge
                                        .copy(fontWeight = FontWeight.ExtraBold)
                                )
                            }
                        }
                    }
                }

                // Yangi Ariza (Request) Card
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(primaryBlue.copy(alpha = 0.85f))
                            .border(
                                1.dp,
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.4f),
                                        Color.Transparent
                                    )
                                ),
                                RoundedCornerShape(24.dp)
                            )
                            .clickable { onNavigateToAriza() }
                    ) {
                        Row(
                            modifier = Modifier.padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Description,
                                    null,
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(stringResource(R.string.new_request),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    style = MaterialTheme.typography.titleMedium
                                        .copy(fontWeight = FontWeight.Bold))
                                Text(stringResource(R.string.request_desc),
                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowForward,
                                null, tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }

            // Grid Menu
            item {
                val Toast_text = stringResource(R.string.you_are_already_have_what_you_want_to)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    MenuCard(
                        title = stringResource(R.string.attendance),
                        subtitle = stringResource(R.string.attendance_check),
                        icon = Icons.Default.Security,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f),
                        onclick = {title ->
                            if(currentScreen!= Screen.Status){
                                onNavigateToStatus()
                            }else{
                                Toast.makeText(
                                    context,
                                    Toast_text,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                        }
                    )
                    MenuCard(
                        title = stringResource(R.string.campus_library),
                        subtitle = stringResource(R.string.digital_resources),
                        icon = Icons.AutoMirrored.Filled.LibraryBooks,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f),
                        onclick = { title ->
                            onNavigateToLibs()
                        }
                    )
                }
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    MenuCard(
                        stringResource(R.string.online_lessons),
                        stringResource(R.string.remote_learning),
                        Icons.Default.ChatBubble,
                        MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.weight(.5f),
                        onclick = {title ->
                            onNavigateToLessons()
                        },
                    )
                    MenuCard(
                        stringResource(R.string.statistics),
                        stringResource(R.string.performance_indicator),
                        Icons.Default.TrackChanges,
                        MaterialTheme.colorScheme.error,
                        modifier=Modifier.weight(.5f),
                        onclick = {title ->
                            onNavigateToStatus()
                        }
                    )
                }
            }
            // GPA Card
            item {
                val gpaState = hemisViewModel?.gpaState?.collectAsState()?.value
                
                LaunchedEffect(Unit) {
                    hemisViewModel?.fetchStudentGpa()
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                                    Color.Transparent
                                )
                            ),
                            RoundedCornerShape(32.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            stringResource(R.string.academic_performance),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                letterSpacing = 1.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            val gpaText = when (gpaState) {
                                is UiState.Success -> gpaState.gpa.toString()
                                is UiState.Loading -> "..."
                                else -> "4.5"
                            }
                            val rankText = when (gpaState) {
                                is UiState.Success -> " / Rank: ${gpaState.rank}"
                                else -> ""
                            }
                            Text(
                                gpaText,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 48.sp
                                ),
                                color= MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                stringResource(R.string.current_gpa) + rankText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(0.85f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(primaryBlue.copy(alpha = 0.9f))
                                    .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    stringResource(R.string.semester_end)+ " 90%",
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                            Icon(
                                Icons.Default.Stars,
                                null,
                                tint = accentTeal,
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = 12.dp)
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun MenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    onclick: (title: String)-> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1.0f,
        label = "scale"
    )

    Box(
        modifier = modifier
            .height(160.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.4f))
            .border(
                1.dp,
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        Color.Transparent
                    )
                ),
                RoundedCornerShape(32.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = {
                    onclick(title)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
