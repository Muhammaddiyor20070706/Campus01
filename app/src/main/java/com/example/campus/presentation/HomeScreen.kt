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
        {},
        listOf(
            ArizaModel(
                userLogin = "",
                Destination = "",
                Reason = "",
                Departure = "",
                ReturnDate = "",
                Contact = "",
                Time = "",
                state = "Approved"
            )
        )
    )
}
@Composable
fun HomeScreen(
    User: UserModel,
    onSettings: () -> Unit,
    Arizalarim: List<ArizaModel>
) {
    val darkBlue = Color(0xFF13234F)
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }
    val pendinglist : ArrayList<ArizaModel> = ArrayList()
    val approvedlist : ArrayList<ArizaModel> = ArrayList()
    for (i in 0..Arizalarim.size){
        if (Arizalarim[i].state=="Approved"){
            approvedlist.add(Arizalarim[i])

        }else if (Arizalarim[i].state=="pending"){
            pendinglist.add(Arizalarim[i])
        }
    }
    var total by remember { mutableIntStateOf(Arizalarim.size) }
    var Pending by remember { mutableIntStateOf(pendinglist.size) }
    var Approved by remember { mutableIntStateOf(0) }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBlue)
    ) {
        // --- TOP SECTION ---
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
                            text = User.FullName,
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
                        text = "🏠 Room ${User.Qavat} ${User.Xona} • ${User.Guruh}",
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
                    StatCard(total.toString(), "Total", Modifier.weight(1f))
                    StatCard(Pending.toString(), "Pending", Modifier.weight(1f), textColor = Color(0xFFFBBF24))
                    StatCard(Approved.toString(), "Approved", Modifier.weight(1f), textColor = Color(0xFF34D399))
                }
            }
        }

        // --- BOTTOM SECTION (White Content Area) ---
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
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

                items(Arizalarim.size) { index ->
                    val ariza = Arizalarim[index]
                    RequestListItem(
                        title = ariza.Destination,
                        dateTime = "${ariza.Departure} • ${ariza.Time}",
                        status = ariza.state,
                        statusColor = if (ariza.state == "Approved") Color(0xFF10B981) else Color(0xFFF59E0B),
                        icon = Icons.Default.MeetingRoom,
                        hasTimeline = true,
                        departureDate = ariza.Departure,
                        returnDate = ariza.ReturnDate
                    )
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
