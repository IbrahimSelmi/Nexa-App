package com.example.n7

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sss.R
//import com.example.sss.ui.theme.AppTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class NexaProduct(
    val id: Int,
    val image: Int,
    val images: List<Int>,
    val name: String,
    val category: String,
    val price: Int,
    val rating: String
)

@Composable
fun S3(navController: NavController) {
    val fullMenuProduct = listOf(
        NexaProduct(
            1, R.drawable.ju3, listOf(
                R.drawable.ju3, R.drawable.ju1, R.drawable.ju2
            ), "Supreme Juice", "Drinks 🥤", 180, "4.9"
        ),
        NexaProduct(
            2, R.drawable.ju3, listOf(
                R.drawable.ju1, R.drawable.ju2, R.drawable.ju3
            ), "Supreme Juice", "Drinks 🥤", 180, "4.9"
        ),
        NexaProduct(
            9, R.drawable.c4, listOf(
                R.drawable.c4, R.drawable.ju2, R.drawable.c1
            ), "Nexa Special Mojito", "Desserts 🍰", 45, "4.9"
        ),
        NexaProduct(
            4, R.drawable.c2, listOf(
                R.drawable.c2, R.drawable.c1, R.drawable.sticars
            ), "Supreme Cake", "Desserts 🍰", 180, "4.9"
        ),
        NexaProduct(
            7,
            R.drawable.sh2,
            listOf(R.drawable.sh2, R.drawable.sh1),
            "Supreme Shoarma",
            "Burgers 🍔",
            180,
            "4.9"
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F13))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(120.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Explore Our Menu",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "✨ Exclusive",
                    color = Color(0xFF451093),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                fullMenuProduct.forEach { produc ->
                    LuxuryMenuCard(product = produc, navController = navController)
                }
            }

            Spacer(modifier = Modifier.height(50.dp))
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter),
            color = Color(0xFF0F0F13).copy(alpha = 0.9f),
            shadowElevation = 10.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 42.dp, bottom = 18.dp, start = 18.dp, end = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = { navController.popBackStack() },
                    shape = CircleShape,
                    color = Color(0xFF1E1E26),
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "←", color = Color.White, fontSize = 18.sp,
                            fontWeight = FontWeight.Bold)
                    }
                }

                Text(
                    text = "NEXA MENU",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.size(46.dp))
            }
        }
    }
}

@Composable
fun LuxuryMenuCard(product: NexaProduct, navController: NavController) {
    val scope = rememberCoroutineScope()
    var isPressed by remember {
        mutableStateOf(false)
    }
    val cardScale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f, label = "FeaturedScale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(cardScale)
            .shadow(
                elevation = 18.dp, shape = RoundedCornerShape(26.dp)
            )
            .clickable {
                isPressed = true
                scope.launch {
                    delay(50)
                    navController.navigate("S2/${product.id}")
                }
            },
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E26)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(
                        RoundedCornerShape(26.dp)
                    )
            ) {
                val pagerState = rememberPagerState(
                    pageCount = {
                        product.images.size
                    })
                HorizontalPager(
                    state = pagerState, modifier = Modifier.fillMaxSize()
                ) { page ->
                    Image(
                        painter = painterResource(
                            product.images[page]
                        ), contentDescription = product.name,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp),

                    horizontalArrangement = Arrangement.spacedBy(4.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(product.images.size) { index ->
                        Box(
                            modifier = Modifier
                                .size(
                                    if (pagerState.currentPage == index) 8.dp
                                    else 4.dp
                                )
                                .background(
                                    color = if (pagerState.currentPage == index) Color.Cyan
                                    else Color.White.copy(
                                        alpha = 0.7f
                                    ),
                                    shape = CircleShape
                                )
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.BottomEnd),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0F0F13).copy(alpha = 0.7f)
                ) {
                    Text(
                        text = product.category,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.name,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "⭐", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = product.rating,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${product.price} EGP",
                        color = Color(0xFF6C63FF),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black
                    )

                    Button(
                        onClick = {
                            navController.navigate("S2/${product.id}")
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C63FF)),
                        modifier = Modifier.height(42.dp)
                    ) {
                        Text(
                            text = "Order Now",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}