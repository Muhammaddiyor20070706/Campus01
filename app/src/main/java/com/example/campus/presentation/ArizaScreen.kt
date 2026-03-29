package com.example.campus.presentation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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
    ArizaScreen({}, UserModel(
        FullName = "Millajonov Muhammaddiyor",
        Fakultet = "Muhandislik",
        Guruh = "CYB25-103B",
        Qavat = "6",
        Xona = "9",
        password = "2007",
        Login = "Alfraganus",
        AccesLevel = 3
    ))
}
@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArizaScreen(
    onBack: () -> Unit,
    User: UserModel,
) {
    val darkBlue = Color(0xFF13234F)
    val sectionTitleColor = Color(0xFF3B82F6)

    var destination by rememberSaveable { mutableStateOf("") }
    var reason by rememberSaveable { mutableStateOf("") }
    var departure by rememberSaveable { mutableStateOf("") }
    var returnDate by rememberSaveable { mutableStateOf("") }
    var contact by rememberSaveable { mutableStateOf("+998 ") }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .background(Color.LightGray, RoundedCornerShape(2.dp))
                        .align(Alignment.CenterHorizontally)
                )
                TopAppBar(
                    title = { },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = darkBlue)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            }
        },
        containerColor = Color.White
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "Exit Request",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = darkBlue
                    )
                    Text(
                        text = "Room ${User.Xona} •Qavat ${User.Qavat} \n ${User.FullName}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        fontFamily = FontFamily.Serif
                    )
                }
            }

            // --- Destination Details ---
            item {
                RequestSection(
                    icon = Icons.Default.LocationOn,
                    title = "Destination Details",
                    color = sectionTitleColor
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        CustomTextField(
                            value = destination,
                            onValueChange = { destination = it },
                            placeholder = "Destination *",
                            icon = "📌",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        CustomTextField(
                            value = reason,
                            onValueChange = { reason = it },
                            placeholder = "Reason for leaving *",
                            icon = "📝",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                    }
                }
            }

            // --- Travel Dates ---
            item {
                RequestSection(
                    icon = Icons.Default.CalendarMonth,
                    title = "Travel Dates",
                    color = sectionTitleColor
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        CustomTextField(
                            value = departure,
                            onValueChange = { departure = it },
                            placeholder = "01.01.2026",
                            icon = "✈️",
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                        CustomTextField(
                            value = returnDate,
                            onValueChange = { returnDate = it },
                            placeholder = "01.01.2026",
                            icon = "🛬",
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                    }
                }
            }

            // --- Contact ---
            item {
                RequestSection(
                    icon = Icons.Default.Phone,
                    title = "Contact",
                    color = sectionTitleColor
                ) {
                    CustomTextField(
                        value = contact,
                        onValueChange = { contact = it },
                        placeholder = "Phone Number",
                        icon = "📱",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )
                }
            }

            item {

                val db = Firebase.firestore
                Button(
                    onClick = {
//                        val current = LocalDateTime.now()
//                        val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
//                        val currentDate = current.format(dateFormatter)

                        val Ariza = ArizaModel(
                            User = User,
                            Destination = destination,
                            Reason = reason,
                            Departure = departure,
                            ReturnDate = returnDate,
                            Contact = contact,
                            Time = "12:00",
                            state = "Pending"
                        )

                        db.collection("Ariza").add(Ariza)
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    enabled = departure.isNotBlank()&&
                            returnDate.isNotBlank()&&
                            destination.isNotBlank()&&
                            reason.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
                ) {
                    Text(
                        text = "Send Request →",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = Color.White
                    )
                }
            }
            
            item { Spacer(modifier = Modifier.height(24.dp)) }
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
                tint = Color.Red.copy(alpha = 0.7f),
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
    keyboardOptions: KeyboardOptions
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { 
            Text(
                text = placeholder, 
                color = Color.Gray.copy(alpha = 0.6f),
                fontFamily = FontFamily.Serif
            ) 
        },
        leadingIcon = { 
            Text(text = icon, modifier = Modifier.padding(start = 8.dp)) 
        },
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(20.dp),
        keyboardOptions = keyboardOptions,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF1F5F9),
            unfocusedContainerColor = Color(0xFFF1F5F9),
            disabledContainerColor = Color(0xFFF1F5F9),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ),
        singleLine = true
    )
}
