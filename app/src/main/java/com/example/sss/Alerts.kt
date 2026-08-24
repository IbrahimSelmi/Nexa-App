package com.example.sss.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sss.AppThemee
import com.example.sss.R
data class NotificationItem(
    val title: String,
    val message: String,
    val imageRes: Int,
    val time: String
)
private object LuxuryGoldTheme {
    val DeepBlack = Color(0xFF09090C)
    val CardDark = Color(0xFF14141A)
    val CardSurface = Color(0xFF1E1E26)
    val GoldPrimary = Color(0xFFD4AF37)
    val GoldLight = Color(0xFFFFDF73)
    val TextWhite = Color.White
    val TextMuted = Color(0xFFA0A0AB)
}

@Composable
fun Alerts(navController: NavController) {
    val notificationsList = remember {
        mutableStateListOf(
            NotificationItem("طلب ناجح 🎉", "تم قبول طلبك وجاري التجهيز الآن بكل جوارحنا.",
                R.drawable.n2, "منذ 10 دقائق"),
            NotificationItem("عرض خاص 🍔", "احصل على خصم 20% على وجبات البيرجر المميزة اليوم.",
                R.drawable.n1, "منذ ساعة"),
            NotificationItem("تحديث التطبيق 🚀", "تم إضافة ميزات فاخرة جديدة لتجربة استخدام أفضل.",
                R.drawable.n3, "منذ يوم")
        )
    }
    Scaffold(
        containerColor = LuxuryGoldTheme.DeepBlack,
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                contentAlignment = Alignment.Center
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
                        IconButton(onClick = { navController.navigate("Profile") }) {
                            Text(text = "👤", fontSize = 22.sp)
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        onClick = { navController.popBackStack() },
                        shape = RoundedCornerShape(14.dp),
                        color = LuxuryGoldTheme.CardSurface,
                        shadowElevation = 4.dp,
                        border = BorderStroke(1.dp, LuxuryGoldTheme.GoldPrimary),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = "←", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = LuxuryGoldTheme.TextWhite)
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Notifications",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = LuxuryGoldTheme.GoldPrimary
                    )
                }

                if (notificationsList.isNotEmpty()) {
                    TextButton(onClick = { notificationsList.clear() }) {
                        Text(
                            text = "Clear All",
                            color = LuxuryGoldTheme.GoldLight,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            if (notificationsList.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize().padding(bottom = 50.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "📭", fontSize = 50.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No Notifications Yet",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = LuxuryGoldTheme.TextWhite
                        )
                        Text(
                            text = "We'll notify you when something arrives!",
                            fontSize = 13.sp,
                            color = LuxuryGoldTheme.TextMuted
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(notificationsList) { item ->
                        NotificationCardItem(
                            title = item.title,
                            message = item.message,
                            time = item.time,
                            image = item.imageRes,
                            onClick = {}
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationCardItem(
    title: String,
    message: String,
    time: String,
    image: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryGoldTheme.CardDark)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(LuxuryGoldTheme.GoldPrimary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = image),
                    contentDescription = "Notification Image",
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(22.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = LuxuryGoldTheme.TextWhite
                    )
                    Text(
                        text = time,
                        fontSize = 11.sp,
                        color = LuxuryGoldTheme.TextMuted.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = message,
                    fontSize = 13.sp,
                    color = LuxuryGoldTheme.TextMuted,
                    lineHeight = 18.sp
                )
            }
        }
    }
}