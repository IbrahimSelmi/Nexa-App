package com.example.sss

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.n7.NexaProduct
import com.nexa.app.ui.sss.CartHolder
import com.nexa.app.ui.sss.CartItem
import kotlinx.coroutines.launch

private object LuxuryGoldTheme {
    val DeepBlack = Color(0xFF050507)
    val CardDark = Color(0xFF101015)
    val CardSurface = Color(0xFF1A1A24)
    val GoldPrimary = Color(0xFFE5C158)
    val GoldLight = Color(0xFFFFE885)
    val TextWhite = Color(0xFFFFFFFF)
    val TextMuted = Color(0xFF8E8E9A)
}

@Composable
fun S2(navController: NavController, productId: Int) {
val allProducts = (com.example.nexa.product.trendingProducts +
 com.example.nexa.product.recommendedProducts.distinctBy { it.id })
    val extraAddons = listOf(
        NexaProduct(101, com.example.sss.R.drawable.salat1, listOf(), "سلطة يونانية", "Addons", 25, "4.9"),
        NexaProduct(103, com.example.sss.R.drawable.salat2, listOf(), "سلطة زبادي بالخيار", "Addons", 20, "4.8"),
        NexaProduct(107, com.example.sss.R.drawable.salat3, listOf(), "سلطة خضراء خفيفة", "Addons", 20, "4.8"),
        NexaProduct(108, com.example.sss.R.drawable.salat4, listOf(), "سلطة خس بالدجاج", "Addons", 30, "4.9"),
        NexaProduct(109, com.example.sss.R.drawable.salat5, listOf(), "سلطة تونا مميزة", "Addons", 35, "5.0"),
        NexaProduct(119, com.example.sss.R.drawable.fish, listOf(), "جمبري إضافي", "Addons", 60, "4.9"),
        NexaProduct(100, com.example.sss.R.drawable.water, listOf(), "مياه معدنية", "Addons", 10, "4.8"),
        NexaProduct(102, com.example.sss.R.drawable.water2, listOf(), "مياه غازية", "Addons", 15, "4.8"),
        NexaProduct(104, com.example.sss.R.drawable.salat6, listOf(), "سلطة كول سلو", "Addons", 20, "4.7")
    ).distinctBy { it.id }
    val plroduct = allProducts.find { it.id == productId }
    var quantity by remember { mutableStateOf(1) }
    var selectedSize by remember { mutableStateOf("Small") }
    var selectedTab by remember { mutableStateOf(0) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    if (plroduct == null) {
        Box(modifier = Modifier.fillMaxSize().background(LuxuryGoldTheme.DeepBlack),
            contentAlignment = Alignment.Center) {
            Text(text = "Product Not Found ❌", color = LuxuryGoldTheme.TextWhite, fontSize = 18.sp)
        }
        return
    }

    val basePrice = plroduct.price
    val sizeAddedPrice = when (selectedSize) {
        "Medium" -> 40
        "Large" -> 80
        else -> 0
    }
    val unitPrice = basePrice + sizeAddedPrice
    val displayTotalPrice = unitPrice * quantity

    val totalPoints = (displayTotalPrice / 10).toInt()
    val remainder = displayTotalPrice % 500
    val amountNeeded = if (remainder == 0 && displayTotalPrice > 0) 0 else 500 - remainder

    val pagerState = rememberPagerState(initialPage = 0, pageCount = { plroduct.images.size })
    Box(modifier = Modifier.fillMaxSize().background(LuxuryGoldTheme.DeepBlack)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 130.dp)
        ) {
            // معرض الصور الاحترافي
            Box(modifier = Modifier.fillMaxWidth().height(340.dp)) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp))
                ) { page ->
                    Image(
                        painter = painterResource(plroduct.images[page]),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                if (plroduct.images.size > 1) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        repeat(plroduct.images.size) { index ->
                            val isSelected = pagerState.currentPage == index
                            Box(
                                modifier = Modifier
                                    .size(if (isSelected) 10.dp else 6.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) LuxuryGoldTheme.GoldPrimary
                                    else Color.White.copy(alpha = 0.5f))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
                Text(text = plroduct.name, color = LuxuryGoldTheme.TextWhite, fontSize = 26.sp,
                    fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = "$displayTotalPrice EGP", color = LuxuryGoldTheme.GoldLight,
                    fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)

                Spacer(modifier = Modifier.height(16.dp))

                // مربع نقاط الولاء التفاعلي
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = LuxuryGoldTheme.CardSurface,
                    shadowElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⭐ نقاط ولاء NEXA VIP",
                                color = LuxuryGoldTheme.GoldPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "$totalPoints نقطة",
                                color = LuxuryGoldTheme.GoldLight,
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp
                            )
                        }

                        val progressText = if (displayTotalPrice >= 500) {
                            "🎉 مبروك! لقد تجاوزت 500 جنيه ومؤهل لهدية الـ 30 جنيه خصم!"
                        } else {
                            "💡 تسوق بـ $amountNeeded جنيه إضافية لتصل لهدية الـ 30 جنيه!"
                        }

                        Text(
                            text = progressText,
                            color = LuxuryGoldTheme.TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(text = "Choose Size", color = LuxuryGoldTheme.TextWhite, fontSize = 15.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf("Small", "Medium", "Large").forEach { size ->
                        val isSelected = selectedSize == size
                        Surface(
                            onClick = { selectedSize = size },
                            modifier = Modifier.weight(1f).height(46.dp),
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) LuxuryGoldTheme.GoldPrimary else LuxuryGoldTheme.CardSurface
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = size,
                                    color = if (isSelected) LuxuryGoldTheme.DeepBlack else
                                        LuxuryGoldTheme.TextMuted,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { selectedTab = 0 },
                        modifier = Modifier.weight(1f).height(44.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (selectedTab == 0) LuxuryGoldTheme.GoldPrimary else LuxuryGoldTheme.CardSurface)
                    ) {
                        Text(text = "قوائم متشابهة", color = if (selectedTab == 0) LuxuryGoldTheme.DeepBlack else LuxuryGoldTheme.TextMuted, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { selectedTab = 1 },
                        modifier = Modifier.weight(1f).height(44.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (selectedTab == 1) LuxuryGoldTheme.GoldPrimary else LuxuryGoldTheme.CardSurface)
                    ) {
                        Text(text = "الإضافات والخدمات", color = if (selectedTab == 1) LuxuryGoldTheme.DeepBlack else LuxuryGoldTheme.TextMuted, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                val currentList = if (selectedTab == 0) {
                    allProducts.filter { it.category.lowercase() == plroduct.category.lowercase() && it.id != plroduct.id }
                } else {
                    extraAddons
                }

                if (currentList.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                        currentList.chunked(2).forEach { rowItems ->
                     Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                rowItems.forEach { item ->
                                    Surface(
                                        onClick = {
                                            if (selectedTab == 0) navController.navigate("S2/${item.id}")
                                        },
                                        shape = RoundedCornerShape(18.dp),
                                        color = LuxuryGoldTheme.CardSurface,
                                        modifier = Modifier.weight(1f).height(180.dp)
                                    ) {
                                        Column(modifier = Modifier.fillMaxSize().padding(10.dp),
                                            verticalArrangement = Arrangement.SpaceBetween) {
                                            Box(modifier = Modifier.fillMaxWidth().height(90.dp).
                                            clip(RoundedCornerShape(14.dp))) {
                                                Image(
                                                    painter = painterResource(id = item.image),
                                                    contentDescription = null,
                                                    modifier = Modifier.fillMaxSize(),
                                                    contentScale = ContentScale.Crop
                                                )
                                                IconButton(
                                                    onClick = {
                                 val existing = CartHolder.cartItems.find { c -> c.name == item.name }
                                     if (existing != null) {
                                             existing.quantity += 1
                                               } else {
                                      CartHolder.cartItems.add(
                                                   CartItem(
                                           image = item.image,
                                           name = item.name,
                                           price = item.price,
                                          initialQuantity = 1,
                                           size = "Standard"
                                  )
                          )
                              }
                    scope.launch {
       snackbarHostState.showSnackbar("تمت إضافة ${item.name} بنجاح 🛒")
                        }
                      },
    modifier = Modifier.align(Alignment.TopEnd).size(30.dp).background(LuxuryGoldTheme.GoldPrimary, CircleShape)
                 ) {
            Text(text = "+", color = LuxuryGoldTheme.DeepBlack, fontWeight = FontWeight.Black)
                           }
                      }

              Text(text = item.name, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                  maxLines = 1)
      Text(text = "${item.price} EGP", color = LuxuryGoldTheme.GoldLight, fontSize = 12.sp,
          fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                                if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter),
            color = LuxuryGoldTheme.DeepBlack.copy(alpha = 0.95f),
            shadowElevation = 12.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 44.dp, bottom = 14.dp, start = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.size(42.dp).background(LuxuryGoldTheme.CardSurface, CircleShape)
                ) {
                    Text(text = "←", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

                Text(
                    text = "NEXA VIP DETAILS",
                    color = LuxuryGoldTheme.GoldLight,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.5.sp
                )

                IconButton(
                    onClick = { navController.navigate("CheckoutScreen") },
                    modifier = Modifier.size(42.dp).background(LuxuryGoldTheme.CardSurface, CircleShape)
                ) {
                    Text(text = "🛒", fontSize = 16.sp)
                }
            }
        }

        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 100.dp))

        Surface(
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
            color = LuxuryGoldTheme.CardDark,
            shadowElevation = 24.dp,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.background(LuxuryGoldTheme.CardSurface, RoundedCornerShape(16.dp)).padding(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    IconButton(onClick = { if (quantity > 1) quantity-- }, modifier = Modifier.size(34.dp)) {
                        Text(text = "-", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(text = "$quantity", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    IconButton(onClick = { quantity++ }, modifier = Modifier.size(34.dp)) {
                        Text(text = "+", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Button(
                    onClick = {
                        val finalItemName = "${plroduct.name} ($selectedSize)"
                        val existingCartItem = CartHolder.cartItems.find { c -> c.name == finalItemName }

                        if (existingCartItem != null) {
                            existingCartItem.quantity += quantity
                        } else {
                            CartHolder.cartItems.add(
                                CartItem(
                                    name = finalItemName,
                                    price = unitPrice,
                                    initialQuantity = quantity,
                                    size = selectedSize,
                                    image = plroduct.image
                                )
                            )
                        }
                        navController.navigate("CheckoutScreen")
                    },
                    modifier = Modifier.weight(1f).height(54.dp).padding(start = 14.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = LuxuryGoldTheme.GoldPrimary)
                ) {
                    Text(
                        text = "ADD TO CART",
                        color = LuxuryGoldTheme.DeepBlack,
                        fontWeight = FontWeight.Black,
                        fontSize = 15.sp,
                        letterSpacing = 1.2.sp
                    )
                }
            }
        }
    }
}