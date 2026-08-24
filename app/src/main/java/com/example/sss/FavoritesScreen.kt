package com.example.sss

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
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
import com.example.n7.NexaProduct
import kotlinx.coroutines.launch

object FavoritesHolder {
    val favoriteItems = mutableStateListOf<NexaProduct>()
    fun toggleFavorite(product: NexaProduct): String {
        return if (favoriteItems.contains(product)) {
            favoriteItems.remove(product)
            "تمت الإزالة من المفضلة ❌"
        } else {
            favoriteItems.add(product)
            "تمت الإضافة بنجاح إلى المفضلة ❤️"
        }
    }
}

object AppThemee {
    val Background = Color(0xFF0F0F13)
    val Surface = Color(0xFF1E1E24)
    val Primary = Color(0xFFFF9800)
    val TextMain = Color(0xFFFFFFFF)
    val TextMuted = Color(0xFFB0B0B0)
    val BorderColor = Color(0xFF2A2A32)
}

@Composable
fun FavoriteGridCard(
    product: NexaProduct, navController: NavController, onRemoveClick: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(243.dp)
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
            .clickable {
                navController.navigate("S2/${product.id}")
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppThemee.Surface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            ) {
                Image(
                    painter = painterResource(product.image),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                IconButton(
                    onClick = {
                        val message = FavoritesHolder.toggleFavorite(product)
                        onRemoveClick(message)
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(32.dp)
                        .background(Color.Black.copy(alpha = 0.5f), shape = CircleShape)
                ) {
                    Text(
                        text = "❤️", fontSize = 14.sp
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = product.name,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${product.price} EGP",
                        color = AppThemee.Primary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Surface(
                    onClick = { navController.navigate("S2/${product.id}") },
                    shape = RoundedCornerShape(10.dp),
                    color = AppThemee.Primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "View Details",
                            color = Color.Black,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(navController: NavController) {
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }, containerColor = AppThemee.Background,
        // 1. ضفنا شريط التنقل السفلي هنا في الـ Scaffold عشان يثبت تحت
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
                        IconButton(onClick = { navController.navigate("CheckoutScreen") }) {
                            Text(text = "🛒", fontSize = 22.sp)
                        }
                        IconButton(onClick = { navController.navigate("Profile") }) {
                            Text(
                                text = "👤" + "", fontSize = 22.sp
                            )
                        }
                    }
                }
            }
        }) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "My Favorites ❤️",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)
                )
                if (FavoritesHolder.favoriteItems.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "💔", fontSize = 40.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Your heart is empty!",
                                color = AppThemee.TextMuted,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else {
                     LazyVerticalGrid (columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 90.dp)
                    ) {
                        items(FavoritesHolder.favoriteItems) { product ->
                            FavoriteGridCard(
                                product = product,
                                navController = navController,
                                onRemoveClick = { msg ->
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar(msg)
                                    }
                                })
                        }
                    }
                }
            }
        }
    }
}