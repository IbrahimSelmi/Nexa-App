package com.example.sss.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.n7.NexaProduct
import com.example.sss.AppThemee

@Composable
fun Menu(
    navController: NavController,
    allProducts: List<NexaProduct>
) {
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = listOf("All", "Pizza 🍕", "Burgers 🍔", "Drinks 🥤", "Desserts 🍰")

    val filteredProducts = if (selectedCategory == "All") {
        allProducts
    } else {
        allProducts.filter { it.category == selectedCategory }
    }

    Scaffold(
        containerColor = AppThemee.Background,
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

                        IconButton(onClick = { navController.navigate("FavoritesScreen") }) {
                            Text(text = "❤️", fontSize = 22.sp)
                        }
                        IconButton(onClick = { navController.navigate("CheckoutScreen") }) {
                            Text(text = "🛒", fontSize = 22.sp)
                            IconButton(onClick = { navController.navigate("Profile") }) {
                                Text(text = "👤", fontSize = 22.sp)
                            }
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
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = { navController.popBackStack() },
                    shape = RoundedCornerShape(14.dp),
                    color = AppThemee.Surface,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, AppThemee.BorderColor),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "←",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = AppThemee.TextMain
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "Full Menu 🍽️",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AppThemee.TextMain
                    )
                    Text(
                        text = "Choose your favorite meal",
                        fontSize = 12.sp,
                        color = AppThemee.TextMuted
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        onClick = { selectedCategory = category },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) AppThemee.Primary else AppThemee.Surface,
                        shadowElevation = if (isSelected) 6.dp else 1.dp,
                        border = if (!isSelected) BorderStroke(1.dp, AppThemee.BorderColor) else null
                    ) {
                        Box(
                            modifier = Modifier
                                .height(40.dp)
                                .padding(horizontal = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = category,
                                color = if (isSelected) Color.White else AppThemee.TextMuted,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredProducts) { product ->
                    MenuCardItem(
                        product = product,
                        onClick = {
                            navController.navigate("S2/${product.id}")
                        }
                    )
                }
            }
        }
    }
}
@Composable
fun MenuCardItem(
    product: NexaProduct,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppThemee.Surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
      verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(AppThemee.Primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = product.name,
                    color = AppThemee.TextMain,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = product.category,
                    color = AppThemee.TextMuted,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${product.price} EGP",
                        color = AppThemee.Primary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = AppThemee.Primary.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = "⭐ ${product.rating}",
                            color = AppThemee.TextMain,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}