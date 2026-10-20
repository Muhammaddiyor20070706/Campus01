package com.example.campus.presentation

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus.data.ArizaState
import com.example.campus.data.UserModel
import com.example.campus.R
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.util.Calendar


@Preview(showBackground = true)
@Composable
private fun Preview() {
    ArizaScreen(
        onBack = {},
        user = UserModel(
            login = "",
            fullName = "",
            faculty = "",
            group = "",
            floor = "",
            room = "",
            password = "",
            accessLevel = 0
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArizaScreen(
    onBack: () -> Unit,
    user: UserModel,
    arizaViewModel: com.example.campus.data.ArizaViewModel? = null
) {
    val primary = MaterialTheme.colorScheme.primary
    val sectionTitleColor = MaterialTheme.colorScheme.secondary
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val cardBg = MaterialTheme.colorScheme.surface.copy(.4f)
    val defaultPhonePrefix = stringResource(R.string.default_phone_prefix)

    var destination by rememberSaveable { mutableStateOf("") }
    var reason by rememberSaveable { mutableStateOf("") }
    var departure by rememberSaveable { mutableStateOf("") }
    var returnDate by rememberSaveable { mutableStateOf("") }
    var contact by rememberSaveable { mutableStateOf(defaultPhonePrefix) }
    var selectedRecipient by rememberSaveable { mutableStateOf("") }

    val options = listOf(
        stringResource(R.string.tyutor_option),
        stringResource(R.string.dekan_option),
        stringResource(R.string.qavat_sardori_option)
    )

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    @SuppressLint("DefaultLocale")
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
        enter = fadeIn(tween(800))
                + slideInVertically(tween(800)) { it / 4 }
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
                        text = stringResource(R.string.room_floor_user, user.room, user.floor, user.fullName),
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
                                listOf(
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                                    Color.Transparent
                                )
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
                                listOf(
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                                    Color.Transparent
                                )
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

            // Contact
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBg)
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
            // Who?
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBg)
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
                    Column(modifier = Modifier.padding(16.dp)) {
                        RequestSection(
                            icon = Icons.Default.Person,
                            title = stringResource(R.string.recipient),
                            color = sectionTitleColor
                        ) {
                            CustomDropDown(
                                options = options,
                                selectedOption = selectedRecipient,
                                onOptionSelected = { selectedRecipient = it }
                            )
                        }
                    }
                }

            }

            item {
                val time = currentTime()
                Button(
                    enabled = !(destination.isEmpty() || reason.isEmpty() || departure.isEmpty() ||
                            returnDate.isEmpty() || contact.isEmpty() || selectedRecipient.isEmpty()),
                    onClick = {
                        if (arizaViewModel != null) {
                            arizaViewModel.submitRequest(
                                userLogin = user.login,
                                destination = destination,
                                reason = reason,
                                departureDate = departure,
                                returnDate = returnDate,
                                contact = contact,
                                recipient = selectedRecipient,
                                time = time,
                                floor = user.floor,
                                onSuccess = {
                                    android.widget.Toast.makeText(
                                        context,
                                        "Ariza yuborildi!",
                                        android.widget.Toast.LENGTH_SHORT
                                    ).show()
                                    onBack()
                                }
                            )
                        } else {
                            val db = Firebase.firestore
                            val ariza = hashMapOf(
                                "login" to user.login,
                                "destination" to destination,
                                "reason" to reason,
                                "departure" to departure,
                                "returnDate" to returnDate,
                                "contact" to contact,
                                "recipient" to selectedRecipient,
                                "time" to time,
                                "state" to ArizaState.Pending.name,
                                "floor" to user.floor
                            )
                            db.collection("Ariza").add(ariza)
                            android.widget.Toast.makeText(
                                context,
                                "Ariza yuborildi!",
                                android.widget.Toast.LENGTH_SHORT
                            ).show()
                            onBack()
                        }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDropDown(
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val cardBg = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
    
    // Interaction states
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
        label = "bounceScale"
    )

    val arrowRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(300),
        label = "arrowRotation"
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        // --- Trigger (Glass Look) ---
        Row(
            modifier = Modifier
                .menuAnchor()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
                )
                .border(
                    1.dp,
                    if (expanded) Brush.verticalGradient(
                        listOf(MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), Color.Transparent)
                    ) else Brush.verticalGradient(
                        listOf(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), Color.Transparent)
                    ),
                    RoundedCornerShape(20.dp)
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = { expanded = !expanded }
                )
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "👤", modifier = Modifier.padding(end = 8.dp))
                Text(
                    text = if (selectedOption.isEmpty()) stringResource(R.string.recipient) else selectedOption,
                    color = if (selectedOption.isEmpty()) 
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    else 
                        MaterialTheme.colorScheme.onSurface,
                    fontFamily = FontFamily.Serif,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = if (expanded) MaterialTheme.colorScheme.primary 
                       else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.rotate(arrowRotation)
            )
        }

        // --- Menu (Liquid Glass Look) ---
        // Overriding theme locally to force transparency and specific shapes
        MaterialTheme(
            colorScheme = MaterialTheme.colorScheme.copy(surface = Color.Transparent),
            shapes = MaterialTheme.shapes.copy(extraSmall = RoundedCornerShape(24.dp))
        ) {
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .background(Color.Transparent)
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
                Column(
                    modifier = Modifier
                        .background(cardBg)
                        .fillMaxWidth()
                ) {
                    options.forEach { option ->
                        val isSelected = option == selectedOption
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    ),
                                    color = if (isSelected) MaterialTheme.colorScheme.primary 
                                            else MaterialTheme.colorScheme.onSurface,
                                    fontFamily = FontFamily.Serif
                                )
                            },
                            onClick = {
                                onOptionSelected(option)
                                expanded = false
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                                    else Color.Transparent
                                ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun currentTime(): Long {
    var currentTime by remember {
        androidx.compose.runtime.mutableLongStateOf(System.currentTimeMillis())
    }
    return currentTime
}
