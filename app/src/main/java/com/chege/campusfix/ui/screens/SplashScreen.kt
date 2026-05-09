package com.chege.campusfix.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.chege.campusfix.R
import com.chege.campusfix.navigation.ROUTE_LOGIN
import kotlinx.coroutines.delay
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(2500)
        navController.navigate(ROUTE_LOGIN) {
            popUpTo("splash") {
                inclusive = true

            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D47A1),
                        Color(0xFF42A5F5)

                    )
                )
            )
            .padding(24.dp)


    )
        {

            Image(
                painter = painterResource(id = R.drawable.campusbackground),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.22f),

                contentScale = ContentScale.Crop
            )

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Image(
                painter = painterResource(id = R.drawable.school),
                contentDescription = "CampusFix Logo",
                modifier = Modifier.size(180.dp)

            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "CampusFix",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif

            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Report. Track. Resolve.",
                color = Color.White.copy(alpha = 0.95f),
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif

            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .align(Alignment.BottomCenter)
                .background(
                    color = Color.White.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(
                        topStart = 60.dp,
                        topEnd = 60.dp
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(
                text = "Loading CampusFix...",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium

            )

            Spacer(modifier = Modifier.height(20.dp))

            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(6.dp),
                color = Color.White,
                trackColor = Color.White.copy(alpha = 0.35f)
            )
        }
    }
}
