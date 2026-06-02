package com.example.campus.presentation

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.TextButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.campus.Data.UserModel
import com.example.campus.R
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParametrlarScreen(
    user: UserModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val primary = MaterialTheme.colorScheme.primary
    val accentTeal = MaterialTheme.colorScheme.tertiary
    val cardBg = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var content by remember {
        mutableStateOf<@Composable () -> Unit>(@Composable { Surface(color = Color.Transparent) { } })
    }
    var title: String by rememberSaveable { mutableStateOf("") }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(800)) + slideInVertically(tween(800)) { it / 4 }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Surface(
                    modifier = Modifier
                        .size(120.dp)
                        .border(2.dp, primary, CircleShape)
                        .padding(4.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_2026_03_07_23_31_02),
                        contentDescription = "Profile Picture",
                        modifier = Modifier.clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
                Surface(
                    modifier = Modifier
                        .size(32.dp)
                        .offset(x = (-4).dp, y = (-4).dp),
                    shape = CircleShape,
                    color = primary
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        IconButton(
                            onClick = {}
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }



                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = user.FullName,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = primary
                )
                Text(
                    text = "Student ID: #SF-2024-8891",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary.copy(.7f)
                )
            }


            // Academic Path Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(32.dp)
                        )
                ) {
                    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                        // Blue indicator strip
                        Box(
                            modifier = Modifier.width(6.dp)
                                .fillMaxHeight().background(accentTeal)
                        )

                        Column(modifier = Modifier.padding(24.dp)) {
                            Text(
                                "ACADEMIC PATH",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
                                    letterSpacing = 1.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Computer Science",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = primary

                                )
                            )
                            Text(
                                "Year 3 • Undergraduate",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary.copy(.7f)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                AcademicStat(
                                    "CURRENT GPA",
                                    "4.8"
                                )
                                AcademicStat(
                                    "CREDITS EARNED",
                                    "92"
                                )
                            }
                        }
                    }
                }
            }


            // Account Settings Section
            item {
                SectionHeader("ACCOUNT SETTINGS")
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(32.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        ProfileSettingItem(
                            Icons.Default.Person,
                            "Edit Profile",
                            onclick = {
                                title = "Edit Profile"
                                content = { EditProfileContent() }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.Default.Notifications,
                            "Notification Preferences",
                            onclick = {
                                title = "Notifications"
                                content = { SimpleDialogText("Manage your app notifications here.") }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.Default.Security,
                            "Privacy & Security",
                            onclick = {
                                title = "Privacy & Security"
                                content = { SimpleDialogText("Security settings and password management.") }
                                showDialog = true
                            }
                        )
                    }
                }
            }
            // Institutional Section
            item {
                SectionHeader("INSTITUTIONAL")
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(32.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        ProfileSettingItem(
                            Icons.Default.Description,
                            "University Documents",
                            onclick = {
                                title = "Documents"
                                content = { SimpleDialogText("Access your official university records.") }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.AutoMirrored.Filled.MenuBook,
                            "Student Handbook",
                            onclick = {
                                title = "Handbook"
                                content = { SimpleDialogText("Rules and regulations for students.") }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.AutoMirrored.Filled.Help,
                            "Contact Support",
                            onclick = {
                                title = "Support"
                                content = { SimpleDialogText("Need help? Contact our support team.") }
                                showDialog = true
                            }
                        )
                    }
                }
            }
            // Logout Button
            item {
                Button(
                    onClick = { 
                        title = "Logout"
                        content = { LogoutDialogContent { showDialog = false } }
                        showDialog = true 
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f),
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.Logout,
                        null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Logout",
                        style = MaterialTheme.typography
                            .titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "SCHOLAR FLOW V4.2.0 INSTITUTIONAL BUILD",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary.copy(.7f),
                    letterSpacing = 1.sp
                )
            }
            item { Spacer(modifier = Modifier.height(100.dp)) }

        }
    }
    if (showDialog) {
        ShowDialog(
            ondismiss = { showDialog = false },
            content = content,
            title = title
        )
    }
}

@Composable
fun EditProfileContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Full Name: MILLAJONOV", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Faculty: Computer Science", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth()) {
            Text("Update Info")
        }
    }
}

@Composable
fun SimpleDialogText(text: String) {
    Text(
        text = text,
        modifier = Modifier.padding(16.dp),
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
fun LogoutDialogContent(onCancel: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Are you sure you want to logout?")
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onCancel) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { /* Handle actual logout */ }) {
                Text("Logout")
            }
        }
    }
}

@Composable
fun ShowDialog(
    ondismiss: () -> Unit,
    content: @Composable () -> Unit,
    title: String
) {
    Dialog(
        onDismissRequest = { ondismiss() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
                .border(
                    1.dp,
                    Brush.verticalGradient(
                        listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                    ),
                    RoundedCornerShape(24.dp)
                )
        ) {
            // Simulated blur
            Box(modifier = Modifier.matchParentSize().blur(15.dp))
            
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(16.dp))
                content()
            }
        }
    }
}


@Composable
fun ProfileSettingItem(
    icon: ImageVector,
    title: String,
    hasExternalIcon: Boolean = false,
    onclick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable {

                onclick()
            }

            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(40.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceContainer
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    icon,
                    null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            title,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = if (hasExternalIcon)
                Icons.AutoMirrored.Filled.OpenInNew
            else Icons.Default.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary.copy(.7f),
            letterSpacing = 1.sp
        ),
        modifier = Modifier.fillMaxWidth().padding(start = 8.dp, bottom = 12.dp)
    )
}

@Composable
fun AcademicStat(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.height(80.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.5f),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 8.sp
            )
            Text(
                value,
                style = MaterialTheme.typography
                    .headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = MaterialTheme.colorScheme.onSurface.copy(0.7f)
            )
        }
    }
}
