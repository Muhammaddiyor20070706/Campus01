package com.example.campus.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.example.campus.Data.ArizaModel
import com.example.campus.Data.UserModel

@Preview
@Composable
private fun Preview() {
    HomeScreen(
        UserModel(
            Login = "Alfraganus",
            FullName = "",
            Fakultet = "",
            Guruh = "",
            Qavat = "",
            Xona = "",
            password = "",
            AccesLevel = 3
        ),
        {}
    )
}
@Composable
fun HomeScreen(
    user: UserModel,
    onSettings: () -> Unit,
) {
    val darkBlue = Color(0xFF13234F)
    var visible by rememberSaveable { mutableStateOf(false) }
    var arizalarim by rememberSaveable { mutableStateOf<List<ArizaModel>>(emptyList()) }
    
    LaunchedEffect(user) {
        visible = true
        val db = Firebase.firestore
        val collection = db.collection("Ariza")
        
        val query = when (user.AccesLevel) {
            1 -> collection.whereEqualTo("userLogin", user.Login)
            2 -> collection.whereEqualTo("Qavat", user.Qavat)
            3 -> collection
            else -> collection.whereEqualTo("userLogin", user.Login)
        }

        query.addSnapshotListener { value, error ->
            if (error != null) return@addSnapshotListener
            if (value != null) {
                val list = value.documents.mapNotNull { doc ->
                    ArizaModel(
                        id = 0,
                        userLogin = doc.getString("Login") ?: "",
                        Destination = doc.getString("Destination") ?: "",
                        Reason = doc.getString("Reason") ?: "",
                        Departure = doc.getString("Departure") ?: "",
                        ReturnDate = doc.getString("ReturnDate") ?: "",
                        Contact = doc.getString("Contact") ?: "",
                        Time = doc.getString("Time") ?: "",
                        state = doc.getString("state") ?: "pending"
                    )
                }
                arizalarim = list
            }
        }
    }
    
    val pendingCount = arizalarim.count { it.state.lowercase() == "pending" }
    val approvedCount = arizalarim.count { it.state.lowercase() == "approved" }
    val totalCount = arizalarim.size
    var showAproveDialog by rememberSaveable { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBlue)
    ) {
        //TOP SECTION
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + slideInVertically(initialOffsetY = { -it / 2 })
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 32.dp)
                    .fillMaxWidth()
            ) {
                // Greeting and Profile Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Good day,",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White.copy(alpha = 0.7f),
                            fontFamily = FontFamily.Serif
                        )
                        Text(
                            text = user.FullName,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp
                            ),
                            color = Color.White,
                            fontFamily = FontFamily.Serif
                        )
                    }

                    // Settings Icon
                    Surface(
                        modifier = Modifier.size(44.dp),
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            IconButton (
                                onClick = onSettings
                            ){
                                Icon(imageVector = Icons.Default.Settings,
                                    contentDescription = null,
                                    tint = Color.White.copy(alpha = 0.8f),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Room and ID info
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "🏠 Room ${user.Qavat} ${user.Xona} • ${user.Guruh}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.8f),
                        fontFamily = FontFamily.Serif
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Statistics Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(totalCount.toString(), "Total", Modifier.weight(1f))
                    StatCard(pendingCount.toString(), "Pending", Modifier.weight(1f), textColor = Color(0xFFFBBF24))
                    StatCard(approvedCount.toString(), "Approved", Modifier.weight(1f), textColor = Color(0xFF34D399))
                }
            }
        }

        // --- BOTTOM SECTION (White Content Area) ---
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White,
            shape = RoundedCornerShape(32.dp, 32.dp, 0.dp, 0.dp) // Updated to correct parameter usage
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 32.dp, start = 24.dp, end = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                item {
                    Text(
                        text = "My Requests",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        color = darkBlue
                    )
                }

                items(arizalarim.size) { index ->
                    val ariza = arizalarim[index]
                    RequestListItem(
                        title = ariza.Destination,
                        dateTime = "${ariza.Departure} • ${ariza.Time}",
                        status = ariza.state,
                        statusColor = when(ariza.state.lowercase()) {
                            "approved" -> Color(0xFF10B981)
                            "rejected" -> Color(0xFFEF4444)
                            else -> Color(0xFFF59E0B)
                        },
                        icon = Icons.Default.MeetingRoom,
                        hasTimeline = true,
                        departureDate = ariza.Departure,
                        returnDate = ariza.ReturnDate,
                        message = "Reason: ${ariza.Reason}"
                    )
                }
            }
            if (showAproveDialog){
                Dialog(
                    onDismissRequest = {
                        showAproveDialog=!showAproveDialog
                    },
                    properties = androidx.compose.ui.window.DialogProperties(
                        usePlatformDefaultWidth = false
                    )
                ) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Button(onClick = {}) {
                            Text("Cancel")
                        }
                        Button(onClick = {}) {
                            Text("Approve")
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun StatCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    textColor: Color = Color.White
) {
    Surface(
        modifier = modifier.height(90.dp),
        color = Color(0xFF2D3B64),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = textColor
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun RequestListItem(
    title: String,
    dateTime: String,
    status: String,
    statusColor: Color,
    icon: ImageVector,
    hasTimeline: Boolean = false,
    message: String? = null,
    departureDate: String = "",
    returnDate: String = ""
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon Container
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF1F5F9)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color(0xFF94A3B8),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF13234F)
                    )
                    Text(
                        text = dateTime,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                // Status Badge
                Surface(
                    color = statusColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (status == "Pending") Icons.Default.HourglassEmpty else Icons.Default.Check,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = status,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = statusColor
                        )
                    }
                }
            }

            if (hasTimeline) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 16.dp),
                    color = Color(0xFFF1F5F9)
                )
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Departure",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                        Text(
                            text = departureDate,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Return",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray
                        )
                        Text(
                            text = returnDate,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }

            if (message != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFF0FDF4),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = message,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF166534)
                        )
                    )
                }
            }
        }
    }
}
