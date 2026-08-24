package com.example.sss.ui.theme

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage

object AppTheme {
    val Background = Color(0xFF0F0F13)
    val Surface = Color(0xFF1E1E24)
    val Primary = Color(0xFFFF9800)
    val PrimaryLight = Color(0xFFFFB74D)
    val TextMain = Color(0xFFFFFFFF)
    val TextMuted = Color(0xFFB0B0B0)
    val BorderColor = Color(0xFF2A2A32)
}

@Composable
fun Profile(navController: NavController, userName: String, userEmail: String) {
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            imageUri = uri
        }
    }
    Scaffold(
        containerColor = AppTheme.Background, bottomBar = {
            Box(
                 modifier = Modifier . fillMaxWidth ().padding(
                        horizontal = 20.dp,
                        vertical = 12.dp
                    ), contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .shadow(elevation = 10.dp, shape = RoundedCornerShape(30.dp)),
                    color = Color(0xFF1E1E24).copy(alpha = 0.90f),
                    shape = RoundedCornerShape(30.dp),
                    border = BorderStroke(1.dp, Color(0xFF2A2A32))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.navigate("Menu") }) {
                            Text(text = "🏠", fontSize = 22.sp)
                        }
                        IconButton(onClick = { navController.navigate("FavoritesScreen") }) {
                            Text(text = "❤️", fontSize = 22.sp)
                        }
                        IconButton(onClick = { navController.navigate("CheckoutScreen") }) {
                            Text(text = "🛒", fontSize = 22.sp)
                        }
                    }
                }
            }
        }) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(top = 70.dp, bottom = 30.dp, start = 24.dp, end = 24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .shadow(elevation = 12.dp, shape = CircleShape)
                        .clip(CircleShape)
                        .background(AppTheme.Primary.copy(alpha = 0.15f))
                        .clickable { galleryLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (imageUri != null) {
                        AsyncImage(
                            model = imageUri,
                            contentDescription = "Profile Picture",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Default Profile",
                            modifier = Modifier.size(60.dp),
                            tint = AppTheme.Primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Tap to change picture",
                    fontSize = 11.sp,
                    color = AppTheme.Primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = if (userName.isBlank()) "Nexa User" else userName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AppTheme.TextMain
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = userEmail, fontSize = 13.sp, color = AppTheme.TextMuted
                )

                Spacer(modifier = Modifier.height(24.dp))

                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 1.dp,
                    color = AppTheme.BorderColor.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ProfileNavigationCard(
                        title = "Explore Menu",
                        subtitle = "Discover delicious items & categories",
                        icon = "🍜",
                        onClick = { navController.navigate("Menu") })

                    ProfileNavigationCard(
                        title = "My Favorites",
                        subtitle = "Check your saved items & products",
                        icon = "❤",
                        onClick = { navController.navigate("FavoritesScreen") })

                    ProfileNavigationCard(
                        title = "Notifications & Alerts",
                        subtitle = "Stay updated with Nexa offers",
                        icon = "🔔",
                        onClick = { navController.navigate("Alerts") })
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter),
                color = AppTheme.Surface,
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .shadow(elevation = 3.dp, shape = RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppTheme.Background)
                            .clickable { navController.popBackStack() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "←",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppTheme.TextMain
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "My Profile 👤",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = AppTheme.TextMain
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileNavigationCard(title: String, subtitle: String, icon: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = AppTheme.Surface,
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, AppTheme.BorderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppTheme.Primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppTheme.TextMain
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle, fontSize = 12.sp, color = AppTheme.TextMuted
                )
            }

            Text(
                text = "➔", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AppTheme.Primary
            )
        }
    }
}