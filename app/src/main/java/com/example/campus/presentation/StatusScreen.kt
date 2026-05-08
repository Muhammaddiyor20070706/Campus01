package com.example.campus.presentation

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus.Data.UserModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatusScreen(
    userdata: UserModel
) {
    val lightGray = Color(0xFFF8FAFC)
    val primaryBlue = Color(0xFF003D95)
    val accentTeal = Color(0xFF2DD4BF)
    val cardBg = Color.White
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "STUDENT PORTAL",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    letterSpacing = 1.sp
                )
            )
            Text(
                "Application Status",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = primaryBlue
                )
            )
        }

        // Application Status Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Summer\nInternship Grant",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Application ID: #SF-2024-0012",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(accentTeal.copy(alpha = 0.6f))
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                "IN\nREVIEW",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = primaryBlue
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Progress Indicator
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusStep("Tyutor", "VERIFIED", Icons.Default.CheckCircle, primaryBlue, true)
                        Box(modifier = Modifier.weight(1f).height(2.dp).background(primaryBlue))
                        StatusStep("Dekan", "IN PROGRESS", Icons.Default.Sync, primaryBlue, true)
                        Box(modifier = Modifier.weight(1f).height(2.dp).background(Color.LightGray))
                        StatusStep("Rektor", "PENDING", Icons.Default.HourglassEmpty, Color.LightGray, false)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Comment Section
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF1F5F9),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "LATEST COMMENT",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "\"Document 4B requires a clearer scan. Please update the internship proposal section by Friday.\" — Dean's Office",
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }
        }

        // Library Section
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Library", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = primaryBlue)
                        Icon(Icons.Default.School, null, tint = primaryBlue, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    LibraryItem("Advanced Algorithm Design", "Due in 3 days", 0.7f, Color.Red)
                    LibraryItem("Digital Governance 101", "Due in 14 days", 0.3f, accentTeal)

                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE0E7FF), contentColor = primaryBlue)
                    ) {
                        Text("Browse Catalog", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Recent Attendance Section
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Recent Attendance", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Your current average: ", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        Text("94%", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = primaryBlue))
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color(0xFF0D9488)))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("ON TRACK", style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF0D9488), fontWeight = FontWeight.Bold))
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Attendance Grid (Manual Rows for exact match)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        AttendanceDay("MON", Icons.Default.Check, true, Modifier.weight(1f))
                        AttendanceDay("TUE", Icons.Default.Check, true, Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        AttendanceDay("WED", Icons.Default.CalendarMonth, true, Modifier.weight(1f), isSpecial = true)
                        AttendanceDay("THU", Icons.Default.Minimize, false, Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        AttendanceDay("FRI", Icons.Default.Minimize, false, Modifier.weight(1f))
                        AttendanceDay("SAT", Icons.Default.Inbox, false, Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        AttendanceDay("SUN", Icons.Default.Inbox, false, Modifier.width(110.dp))
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(100.dp)) }
    }
}

@Composable
fun StatusStep(label: String, status: String, icon: ImageVector, color: Color, isActive: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(if (isActive) color else Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = if (isActive) Color.White else Color.Gray, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
        Text(status, style = MaterialTheme.typography.labelSmall, color = Color.Gray, fontSize = 8.sp)
    }
}

@Composable
fun LibraryItem(title: String, dueDate: String, progress: Float, color: Color) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Book, null, tint = Color.LightGray)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
            Text(dueDate, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = color,
                trackColor = Color(0xFFF1F5F9)
            )
        }
    }
}

@Composable
fun AttendanceDay(day: String, icon: ImageVector, isChecked: Boolean, modifier: Modifier = Modifier, isSpecial: Boolean = false) {
    Surface(
        modifier = modifier.height(80.dp),
        color = Color(0xFFF8FAFC),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(day, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(if (isSpecial) Color(0xFF003D95) else if (isChecked) Color(0xFF2DD4BF) else Color(0xFFE2E8F0)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = if (isChecked || isSpecial) Color.White else Color.Gray, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Preview
@Composable
fun StatusPreview() {
    StatusScreen(
        UserModel(
            Login = "",
            FullName = "",
            Fakultet = "",
            Guruh = "",
            Qavat = "",
            Xona = "",
            password = "",
            AccesLevel = 3
        )
    )
}
