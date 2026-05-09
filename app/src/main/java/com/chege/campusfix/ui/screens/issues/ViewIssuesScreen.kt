package com.chege.campusfix.ui.screens.issues

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.chege.campusfix.R
import androidx.compose.foundation.layout.statusBarsPadding


data class ReportedIssue(
    val title: String,
    val category: String,
    val location: String,
    val date: String,
    val status: String,
    val severity: String,
    val imageRes: Int
)

@Composable
fun ViewIssuesScreen(navController: NavController) {

    val issues = listOf(
        ReportedIssue(
            "Leaky Tap in Washroom",
            "Water",
            "Block A Washrooms",
            "Today, 10:30 AM",
            "Pending",
            "Medium",
            R.drawable.leaky_tap
        ),
        ReportedIssue(
            "Broken Classroom Chair",
            "Furniture",
            "Room 12",
            "Yesterday, 2:15 PM",
            "In Progress",
            "Low",
            R.drawable.broken_chair
        ),
        ReportedIssue(
            "Cracked Pavement",
            "Infrastructure",
            "Near Library Entrance",
            "May 11, 9:00 AM",
            "Pending",
            "High",
            R.drawable.cracked_pavement
        ),
        ReportedIssue(
            "Faulty Bulb",
            "Electricity",
            "Computer Lab 3",
            "May 10, 4:20 PM",
            "Resolved",
            "Low",
            R.drawable.faulty_bulb
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(Color(0xFFF5F8FF))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                onClick = { navController.popBackStack() },
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF071B4D),
                    modifier = Modifier.padding(13.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "Reported Issues",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF071B4D),
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = "Track all campus issues reported.",
                    color = Color(0xFF5F6F89)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SearchBarCard()

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IssueStatCard("12", "Total", Color(0xFF0D6EFD), Modifier.weight(1f))
            IssueStatCard("5", "Pending", Color(0xFFFF9800), Modifier.weight(1f))
            IssueStatCard("3", "Progress", Color(0xFF0D6EFD), Modifier.weight(1f))
            IssueStatCard("4", "Resolved", Color(0xFF18A558), Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChipText("All", true)
            FilterChipText("Pending", false)
            FilterChipText("Resolved", false)
        }

        Spacer(modifier = Modifier.height(18.dp))

        issues.forEach { issue ->
            IssueCard(issue = issue)
            Spacer(modifier = Modifier.height(14.dp))
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFEAF3FF)
            )
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF0D6EFD),
                    modifier = Modifier.size(34.dp)
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = "Thank you for improving campus.",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1)
                    )

                    Text(
                        text = "Your reports help create a safer environment.",
                        color = Color(0xFF5F6F89),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
fun SearchBarCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = Color(0xFF7A88A0)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Search issues...",
                color = Color(0xFF9AA6B8)
            )
        }
    }
}

@Composable
fun IssueStatCard(
    number: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(95.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = number,
                color = color,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = label,
                color = Color(0xFF5F6F89),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun FilterChipText(text: String, selected: Boolean) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (selected) Color(0xFF0D6EFD) else Color.White,
        shadowElevation = if (selected) 4.dp else 1.dp
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
            color = if (selected) Color.White else Color(0xFF0D6EFD),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun IssueCard(issue: ReportedIssue) {

    val statusColor = when (issue.status) {
        "Resolved" -> Color(0xFF18A558)
        "In Progress" -> Color(0xFF0D6EFD)
        else -> Color(0xFFFF9800)
    }

    val severityColor = when (issue.severity) {
        "High" -> Color(0xFFE53935)
        "Medium" -> Color(0xFFFF9800)
        else -> Color(0xFF18A558)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFF0F6FF),
                modifier = Modifier.size(88.dp)
            ) {
                Image(
                    painter = painterResource(id = issue.imageRes),
                    contentDescription = issue.title,
                    modifier = Modifier
                        .padding(12.dp)
                        .alpha(0.95f),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = issue.title,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF071B4D),
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = issue.category,
                    color = Color(0xFF5F6F89),
                    style = MaterialTheme.typography.bodySmall
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color(0xFF5F6F89),
                        modifier = Modifier.size(15.dp)
                    )

                    Text(
                        text = issue.location,
                        color = Color(0xFF5F6F89),
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = Color(0xFF5F6F89),
                        modifier = Modifier.size(15.dp)
                    )

                    Text(
                        text = issue.date,
                        color = Color(0xFF5F6F89),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                StatusBadge(issue.status, statusColor)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = issue.severity,
                    color = severityColor,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = null,
                    tint = Color(0xFF7A88A0),
                    modifier = Modifier.size(18.dp),

                )
            }
        }
    }
}

@Composable
fun StatusBadge(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(50.dp),
        color = color.copy(alpha = 0.12f)
    ) {
        Text(
            text = text,
            color = color,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),

        )
    }
}