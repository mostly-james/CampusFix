package com.chege.campusfix.ui.screens.issues

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.chege.campusfix.R
import androidx.compose.foundation.layout.statusBarsPadding
import com.chege.campusfix.navigation.ROUTE_VIEW_ISSUES

@Composable
fun ReportIssueScreen(navController: NavController) {

    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf("Low") }
    var message by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(Color(0xFFF5F8FF))
    ) {

        Image(
            painter = androidx.compose.ui.res.painterResource(id = R.drawable.campusbackground),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .alpha(0.45f),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Spacer(modifier = Modifier.height(34.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = { navController.popBackStack() },
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    shadowElevation = 4.dp,
                    modifier = Modifier.size(52.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = Color(0xFF071B4D),
                        modifier = Modifier.padding(14.dp)
                    )
                }

                Spacer(modifier = Modifier.width(18.dp))

                Column {
                    Text(
                        text = "Report an Issue",
                        color = Color(0xFF071B4D),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Text(
                        text = "Help improve the campus around you.",
                        color = Color(0xFF5F6F89)
                    )
                }
            }

            Spacer(modifier = Modifier.height(38.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                shape = RoundedCornerShape(topStart = 34.dp, topEnd = 34.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(22.dp)
                ) {

                    InputLabel("Issue Category")
                    CampusTextField(
                        value = category,
                        onValueChange = { category = it },
                        placeholder = "Wi-Fi, Water, Electricity",
                        icon = Icons.Default.Category
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    InputLabel("Issue Title")
                    CampusTextField(
                        value = title,
                        onValueChange = { title = it },
                        placeholder = "Enter a short title",
                        icon = Icons.Default.Edit
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    InputLabel("Location")
                    CampusTextField(
                        value = location,
                        onValueChange = { location = it },
                        placeholder = "Lab 2, Library, Classroom B",
                        icon = Icons.Default.LocationOn
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    InputLabel("Description")
                    CampusTextField(
                        value = description,
                        onValueChange = { description = it },
                        placeholder = "Describe the issue in detail...",
                        icon = Icons.Default.Description,
                        height = 120.dp
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    InputLabel("Severity Level")

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SeverityCard(
                            title = "Low",
                            subtitle = "Minor",
                            selected = severity == "Low",
                            color = Color(0xFF18A558),
                            modifier = Modifier.weight(1f)
                        ) { severity = "Low" }

                        SeverityCard(
                            title = "Medium",
                            subtitle = "Attention",
                            selected = severity == "Medium",
                            color = Color(0xFFFF9800),
                            modifier = Modifier.weight(1f)
                        ) { severity = "Medium" }

                        SeverityCard(
                            title = "High",
                            subtitle = "Urgent",
                            selected = severity == "High",
                            color = Color(0xFFE53935),
                            modifier = Modifier.weight(1f)
                        ) { severity = "High" }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    InputLabel("Attach Photo (Optional)")

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .border(
                                width = 1.dp,
                                color = Color(0xFF90CAF9),
                                shape = RoundedCornerShape(18.dp)
                            )
                            .background(
                                color = Color(0xFFF7FBFF),
                                shape = RoundedCornerShape(18.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFEAF3FF),
                                modifier = Modifier.size(54.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CameraAlt,
                                    contentDescription = null,
                                    tint = Color(0xFF0D6EFD),
                                    modifier = Modifier.padding(14.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column {
                                Text(
                                    text = "Tap to add photo",
                                    color = Color(0xFF0D6EFD),
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Photo upload will be added later",
                                    color = Color(0xFF5F6F89),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    if (message.isNotEmpty()) {
                        Text(
                            text = message,
                            color = Color(0xFF0D47A1),
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    Button(
                        onClick = {
                            if (
                                title.isBlank() ||
                                category.isBlank() ||
                                location.isBlank() ||
                                description.isBlank()
                            ) {
                                message = "Please fill in all required fields"
                            } else {
                                message = "Issue submitted successfully"
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF0D6EFD)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Submit Report",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    TextButton(
                        onClick = {
                            navController.navigate(ROUTE_VIEW_ISSUES)
                        },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("View Reported Issues")
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}

@Composable
fun InputLabel(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF071B4D),
        style = MaterialTheme.typography.titleMedium
    )

    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
fun CampusTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    height: androidx.compose.ui.unit.Dp = 62.dp
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF0D6EFD)
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(height),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF0D6EFD),
            unfocusedBorderColor = Color(0xFFD6E2F0)
        )
    )
}

@Composable
fun SeverityCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) color.copy(alpha = 0.10f) else Color.White
        ),
        border = if (selected) {
            androidx.compose.foundation.BorderStroke(1.dp, color)
        } else {
            androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFD6E2F0))
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (title == "Low") Icons.Default.CheckCircle else Icons.Default.Warning,
                contentDescription = null,
                tint = color
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = title,
                color = color,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = subtitle,
                color = Color(0xFF5F6F89),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}