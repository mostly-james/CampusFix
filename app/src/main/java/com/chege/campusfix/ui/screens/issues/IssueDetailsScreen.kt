package com.chege.campusfix.ui.screens.issues

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun IssueDetailsScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Issue Details",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Issue Title:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = "Broken Electrical Socket")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Category:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = "Electricity")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Location:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = "Computer Lab 3")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Status:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = "Pending")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Description:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "The electrical socket near the back row appears damaged and may be unsafe for students using laptops."
        )
    }
}