package com.example.sss.ui.theme

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.n7.NexaProduct
import com.example.nexa.product
import com.example.sss.FavoritesHolder
import com.example.sss.R
import com.nexa.app.ui.sss.CartHolder
import com.nexa.app.ui.sss.CartItem
import kotlinx.coroutines.launch

@Composable
fun GridProductCard(
    product: NexaProduct,
    navController: NavController,
    onFavoriteClick: (String) -> Unit
) {
    val isFavorite = FavoritesHolder.favoriteItems.contains(product)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(255.dp)
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(20.dp))
            .clickable { navController.navigate("S2/${product.id}") },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E24))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(135.dp)
            ) {
                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                IconButton(
                    onClick = {
                        val msg = FavoritesHolder.toggleFavorite(product)
                        onFavoriteClick(msg)
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(32.dp)
                        .background(Color.Black.copy(alpha = 0.5f), shape = CircleShape)
                ) {
                    Text(
                        text = if (isFavorite) "❤️" else "🤍",
                        fontSize = 13.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = product.name,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = "${product.price} EGP",
                        color = Color(0xFFFF9800),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Surface(
                    onClick = {
                        val existingItem = CartHolder.cartItems.find { it.name == product.name }
                        if (existingItem != null) {
                            existingItem.quantity += 1
                        } else {
                            CartHolder.cartItems.add(
                                CartItem(
                                    image = product.image,
                                    name = product.name,
                                    price = product.price,
                                    initialQuantity = 1,
                                    size = "Standard"
                                )
                            )
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFFF9800),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Add To Cart",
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
fun NexaLuxuryBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF1E1E24), Color(0xFF2C1600), Color(0xFF3D1F00))
                )
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFFF9800)
                ) {
                    Text(
                        text = "Special Offer For March",
                        color = Color.Black,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Get The Best Burger & Food",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Text(
                    text = "Discount up to 20% today",
                    color = Color(0xFFFF9800),
                    fontSize = 11.sp, fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                    modifier = Modifier.height(26.dp)
                ) {
                    Text(
                        text = "Order Now",
                        color = Color.Black,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .shadow(6.dp, RoundedCornerShape(18.dp))
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Color.Black.copy(
                            alpha = 0.7f
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.t1),
                    contentDescription = "Offer Image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop, alignment = Alignment.BottomCenter
                )
            }
        }
    }
}

@Composable
fun CardTabItem(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (isSelected) Color(0xFFFF9800) else Color(0xFF1E1E24),
        shadowElevation = if (isSelected) 6.dp else 2.dp,
        border = if (!isSelected) BorderStroke(1.dp, Color(0xFF2A2A32)) else null,
        modifier = Modifier.height(40.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                color = if (isSelected) Color.Black else Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun S1(navController: NavController) {
    var selectedCategory by remember { mutableStateOf("All") }
    var showPriceFilter by remember { mutableStateOf(false) }
    var showSearchDialog by remember { mutableStateOf(false) }

    var searchQuery by remember { mutableStateOf("") }
    var minPrice by remember { mutableStateOf("") }
    var maxPrice by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val categories = listOf("All", "Burgers 🍔", "Drinks 🥤", "Desserts 🍰", "Coffee☕")
    val filteredProducts = remember(selectedCategory, searchQuery, minPrice, maxPrice) {
        val allProducts = product.recommendedProducts + product.trendingProducts
        allProducts.filter { prod ->
            val categoryMatch = selectedCategory == "All" || prod.category.equals(
                selectedCategory,
                ignoreCase = true
            )
            val searchMatch = searchQuery.isBlank() || prod.name.contains(searchQuery, true)

            val currentPrice = prod.price.toString().toIntOrNull() ?: 0
            val minP = minPrice.toIntOrNull() ?: 0
            val maxP =
                if (maxPrice.isBlank()) Int.MAX_VALUE else (maxPrice.toIntOrNull() ?: Int.MAX_VALUE)
            val priceMatch = currentPrice in minP..maxP

            categoryMatch && searchMatch && priceMatch
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFF0F0F13),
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
                    color = Color(0xFF1E1E24).copy(alpha = 0.85f), // شفافية فخمة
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
                        IconButton(onClick = { }) {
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
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 20.dp)
            ) {

                item(span = { GridItemSpan(2) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { showSearchDialog = true }) {
                            Text(text = "🔍", fontSize = 18.sp)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "Location", color = Color(0xFFB0B0B0), fontSize = 10.sp)
                            Text(
                                text = "Indiranagar 1st Stage",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        IconButton(onClick = { navController.navigate("Alerts") }) {
                            Text(text = "🔔", fontSize = 18.sp)
                        }
                    }
                }

                item(span = { GridItemSpan(2) }) {
                    Box(modifier = Modifier.padding(bottom = 4.dp)) {
                        NexaLuxuryBanner()
                    }
                }

                item(span = { GridItemSpan(2) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        categories.forEach { category ->
                            CardTabItem(
                                title = category,
                                isSelected = selectedCategory == category
                            ) {
                                selectedCategory = category
                            }
                        }
                    }
                }

                item(span = { GridItemSpan(2) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (searchQuery.isBlank() && selectedCategory == "All") "Recommended For You" else "Results for ($selectedCategory)",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            TextButton(onClick = { showPriceFilter = true }) {
                                Text(
                                    text = "⚙️ Price Filter",
                                    color = Color(0xFFFF9800),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                if (filteredProducts.isEmpty()) {
                    item(span = { GridItemSpan(2) }) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "عذراً، لا توجد منتجات مطابقة للبحث!",
                                color = Color.Gray,
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    items(filteredProducts) { prod ->
                        GridProductCard(
                            product = prod,
                            navController = navController,
                            onFavoriteClick = { msg ->
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            }
                        )
                    }
                }
            }

            if (showSearchDialog) {
                AlertDialog(
                    onDismissRequest = { showSearchDialog = false },
                    title = { Text(text = "Search Products", fontWeight = FontWeight.Bold) },
                    text = {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("Enter product name") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = { showSearchDialog = false },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
                        ) {
                            Text("Apply", color = Color.Black)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            searchQuery = ""
                            showSearchDialog = false
                        }) {
                            Text("Clear", color = Color(0xFFFF9800))
                        }
                    }
                )
            }

            if (showPriceFilter) {
                AlertDialog(
                    onDismissRequest = { showPriceFilter = false },
                    title = { Text(text = "Filter By Price", fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = minPrice,
                                onValueChange = { minPrice = it },
                                label = { Text("Min Price (أقل سعر)") },
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = maxPrice,
                                onValueChange = { maxPrice = it },
                                label = { Text("Max Price (أعلى سعر)") },
                                singleLine = true
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = { showPriceFilter = false },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
                        ) {
                            Text("Apply", color = Color.Black)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            minPrice = ""
                            maxPrice = ""
                            showPriceFilter = false
                        }) {
                            Text("Reset", color = Color(0xFFFF9800))
                        }
                    }
                )
            }
        }
    }
}