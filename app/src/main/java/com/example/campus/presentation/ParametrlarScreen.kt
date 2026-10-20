package com.example.campus.presentation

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.runtime.rememberCoroutineScope
import com.example.campus.data.UserDao
import com.example.campus.data.UserModel
import com.example.campus.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParametrlarScreen(
    user: UserModel,
    userDao: UserDao? = null,
    onLogout: () -> Unit = {},
    onUserUpdated: (UserModel) -> Unit = {}
) {
    val coroutineScope = rememberCoroutineScope()
    val primary = MaterialTheme.colorScheme.primary
    val accentTeal = MaterialTheme.colorScheme.tertiary
    val cardBg = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)

    val editProfileTitle = stringResource(R.string.edit_profile)
    val notificationsTitle = stringResource(R.string.notifications_title)
    val privacySecurityTitle = stringResource(R.string.privacy_security)
    val documentsTitle = stringResource(R.string.documents_title)
    val handbookTitle = stringResource(R.string.handbook_title)
    val supportTitle = stringResource(R.string.support_title)
    val logoutTitle = stringResource(R.string.logout)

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
                        contentDescription = stringResource(R.string.profile_picture_desc),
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
                    text = user.fullName,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = primary
                )
                Text(
                    text = stringResource(R.string.student_id_format),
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
                                listOf(
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                                    Color.Transparent
                                )
                            ),
                            RoundedCornerShape(32.dp)
                        )
                ) {
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)) {
                        // Blue indicator strip
                        Box(
                            modifier = Modifier
                                .width(6.dp)
                                .fillMaxHeight()
                                .background(accentTeal)
                        )

                        Column(modifier = Modifier.padding(24.dp)) {
                            Text(
                                stringResource(R.string.academic_path),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
                                    letterSpacing = 1.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                stringResource(R.string.computer_science),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = primary

                                )
                            )
                            Text(
                                stringResource(R.string.year_3_undergrad),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary.copy(.7f)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                AcademicStat(
                                    stringResource(R.string.current_gpa_label),
                                    stringResource(R.string.gpa_value)
                                )
                                AcademicStat(
                                    stringResource(R.string.credits_earned_label),
                                    stringResource(R.string.credits_value)
                                )
                            }
                        }
                    }
                }
            }


            // Account Settings Section
            item {
                SectionHeader(stringResource(R.string.account_settings))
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
                    Column(modifier = Modifier.padding(8.dp)) {
                        ProfileSettingItem(
                            Icons.Default.Person,
                            stringResource(R.string.edit_profile),
                            onclick = {
                                title = editProfileTitle
                                content = {
                                    EditProfileContent(
                                        user = user,
                                        onSave = { updatedUser ->
                                            coroutineScope.launch(Dispatchers.IO) {
                                                userDao?.updateUser(updatedUser)
                                            }
                                            onUserUpdated(updatedUser)
                                            showDialog = false
                                        }
                                    )
                                }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.Default.Notifications,
                            stringResource(R.string.notification_preferences),
                            onclick = {
                                title = notificationsTitle
                                content = { NotificationSettingsContent() }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.Default.Security,
                            stringResource(R.string.privacy_security),
                            onclick = {
                                title = privacySecurityTitle
                                content = { PrivacySecurityContent() }
                                showDialog = true
                            }
                        )
                    }
                }
            }
            // Institutional Section
            item {
                SectionHeader(stringResource(R.string.institutional))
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
                    Column(modifier = Modifier.padding(8.dp)) {
                        ProfileSettingItem(
                            Icons.Default.Description,
                            stringResource(R.string.university_documents),
                            onclick = {
                                title = documentsTitle
                                content = { SimpleDialogText(stringResource(R.string.access_records_desc)) }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.AutoMirrored.Filled.MenuBook,
                            stringResource(R.string.student_handbook),
                            onclick = {
                                title = handbookTitle
                                content = { SimpleDialogText(stringResource(R.string.rules_regulations_desc)) }
                                showDialog = true
                            }
                        )
                        ProfileSettingItem(
                            Icons.AutoMirrored.Filled.Help,
                            stringResource(R.string.contact_support),
                            onclick = {
                                title = supportTitle
                                content = { SimpleDialogText(stringResource(R.string.contact_support_desc)) }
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
                        title = logoutTitle
                        content = { 
                            LogoutDialogContent(
                                onCancel = { showDialog = false },
                                onConfirm = {
                                    showDialog = false
                                    onLogout()
                                }
                            ) 
                        }
                        showDialog = true 
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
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
                        stringResource(R.string.logout),
                        style = MaterialTheme.typography
                            .titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    stringResource(R.string.build_info),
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
fun EditProfileContent(
    user: UserModel,
    onSave: (updatedUser: UserModel) -> Unit
) {
    var fullName by remember { mutableStateOf(user.fullName) }
    var faculty by remember { mutableStateOf(user.faculty) }
    var group by remember { mutableStateOf(user.group) }
    var room by remember { mutableStateOf(user.room) }
    var floor by remember { mutableStateOf(user.floor) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = faculty,
            onValueChange = { faculty = it },
            label = { Text("Faculty") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = room,
                onValueChange = { room = it },
                label = { Text("Room") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            OutlinedTextField(
                value = floor,
                onValueChange = { floor = it },
                label = { Text("Floor") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                val updated = user.copy(
                    fullName = fullName,
                    faculty = faculty,
                    group = group,
                    room = room,
                    floor = floor
                )
                onSave(updated)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.update_info))
        }
    }
}

@Composable
fun NotificationSettingsContent() {
    var pushEnabled by remember { mutableStateOf(true) }
    var smsEnabled by remember { mutableStateOf(false) }
    var arizaAlerts by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Push Notifications", style = MaterialTheme.typography.bodyLarge)
            Switch(checked = pushEnabled, onCheckedChange = { pushEnabled = it })
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("SMS Alerts", style = MaterialTheme.typography.bodyLarge)
            Switch(checked = smsEnabled, onCheckedChange = { smsEnabled = it })
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Exit Request Status Updates", style = MaterialTheme.typography.bodyLarge)
            Switch(checked = arizaAlerts, onCheckedChange = { arizaAlerts = it })
        }
    }
}

@Composable
fun PrivacySecurityContent() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("SQLCipher Database Encryption: Active", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        Text("Passphrase Security: Encrypted", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Institutional credentials and authentication tokens are encrypted using EncryptedSharedPreferences.", style = MaterialTheme.typography.bodySmall)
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
fun LogoutDialogContent(onCancel: () -> Unit, onConfirm: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(stringResource(R.string.logout_confirmation))
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onCancel) {
                Text(stringResource(R.string.cancel))
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = onConfirm) {
                Text(stringResource(R.string.logout))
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
                        listOf(
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                            Color.Transparent
                        )
                    ),
                    RoundedCornerShape(24.dp)
                )
        ) {
            // Simulated blur
            Box(modifier = Modifier
                .matchParentSize()
                .blur(15.dp))
            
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
        modifier = Modifier
            .fillMaxWidth()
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
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, bottom = 12.dp)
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
