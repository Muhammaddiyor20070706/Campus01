package com.example.campus.presentation

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.example.campus.R
import com.example.campus.Data.UserModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArizaScreen(
    onBack: () -> Unit,
    User: UserModel,
) {
    val primary = MaterialTheme.colorScheme.primary
    val sectionTitleColor = MaterialTheme.colorScheme.secondary
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val cardBg = MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)

    var destination by rememberSaveable { mutableStateOf("") }
    var reason by rememberSaveable { mutableStateOf("") }
    var departure by rememberSaveable { mutableStateOf("") }
    var returnDate by rememberSaveable { mutableStateOf("") }
    var contact by rememberSaveable { mutableStateOf(context.getString(R.string.default_phone_prefix)) }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    fun showDatePicker(onDateSelected: (String) -> Unit) {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val formattedDate = String.format("%02d.%02d.%d", dayOfMonth, month + 1, year)
                onDateSelected(formattedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(800)) + slideInVertically(tween(800)) { it / 4 }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Column {
                    Text(
                        text = stringResource(R.string.exit_request),
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = primary
                    )
                    Text(
                        text = stringResource(R.string.room_floor_user, User.Xona, User.Qavat, User.FullName),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = FontFamily.Serif
                    )
                }
            }

            // --- Destination Details ---
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(24.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        RequestSection(
                            icon = Icons.Default.LocationOn,
                            title = stringResource(R.string.destination_details),
                            color = sectionTitleColor
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                CustomTextField(
                                    value = destination,
                                    onValueChange = { destination = it },
                                    placeholder = stringResource(R.string.destination_star),
                                    icon = "📌",
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                                )
                                CustomTextField(
                                    value = reason,
                                    onValueChange = { reason = it },
                                    placeholder = stringResource(R.string.reason_leaving_star),
                                    icon = "📝",
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                                )
                            }
                        }
                    }
                }
            }

            // --- Travel Dates ---
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(24.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        RequestSection(
                            icon = Icons.Default.CalendarMonth,
                            title = stringResource(R.string.travel_dates),
                            color = sectionTitleColor
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                CustomTextField(
                                    value = departure,
                                    onValueChange = { departure = it },
                                    placeholder = stringResource(R.string.departure_star),
                                    icon = "✈️",
                                    modifier = Modifier.weight(1f),
                                    readOnly = true,
                                    onClick = { showDatePicker { departure = it } }
                                )
                                CustomTextField(
                                    value = returnDate,
                                    onValueChange = { returnDate = it },
                                    placeholder = stringResource(R.string.return_star),
                                    icon = "🛬",
                                    modifier = Modifier.weight(1f),
                                    readOnly = true,
                                    onClick = { showDatePicker { returnDate = it } }
                                )
                            }
                        }
                    }
                }
            }

            // --- Contact ---
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBg)
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), Color.Transparent)
                            ),
                            RoundedCornerShape(24.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        RequestSection(
                            icon = Icons.Default.Phone,
                            title = stringResource(R.string.contact),
                            color = sectionTitleColor
                        ) {
                            CustomTextField(
                                value = contact,
                                onValueChange = { contact = it },
                                placeholder = stringResource(R.string.phone_number),
                                icon = "📱",
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        val db = Firebase.firestore
                        val Ariza = hashMapOf(
                            "Login" to User.Login,
                            "Destination" to destination,
                            "Reason" to reason,
                            "Departure" to departure,
                            "ReturnDate" to returnDate,
                            "Contact" to contact,
                            "Time" to "12:00",
                            "state" to "Pending",
                            "Qavat" to User.Qavat
                        )

                        db.collection("Ariza").add(Ariza)
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text(
                        text = stringResource(R.string.send_request_arrow),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun RequestSection(
    icon: ImageVector,
    title: String,
    color: Color,
    content: @Composable () -> Unit
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        content()
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: String,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    Box(modifier = modifier) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                    fontFamily = FontFamily.Serif
                )
            },
            leadingIcon = {
                Text(text = icon, modifier = Modifier.padding(start = 8.dp))
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(20.dp),
            keyboardOptions = keyboardOptions,
            readOnly = readOnly,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                unfocusedContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface
            ),
            singleLine = true
        )
        if (onClick != null) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable {
                        onClick()
                    }
            )
        }
    }
}
