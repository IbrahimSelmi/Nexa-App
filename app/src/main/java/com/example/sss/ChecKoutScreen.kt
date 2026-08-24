package com.nexa.app.ui.sss

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AddBusiness
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowBackIos
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.ShoppingBasket
import androidx.compose.material3.*
import androidx.compose.remote.creation.dsl.onClick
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
import java.util.UUID

class CartItem(
    val id: String = UUID.randomUUID().toString(),
    val image: Int,
    val name: String,
    val price: Int,
    initialQuantity: Int,
    val size: String,
) {
    var quantity by mutableStateOf(initialQuantity)
}

object CartHolder {
    val cartItems = mutableStateListOf<CartItem>()
}

private val GoldPrimary = Color(0xFFE5C158)
private val DarkBackground = Color(0xFF0D0D11)
private val CardBackground = Color(0xFF16161E)
private val SurfaceBorder = Color(0xFF262633)
private val TextMuted = Color(0xFF9E9EA9)

@Composable
fun CheckoutScreen(navController: NavController) {
    val itemsList = CartHolder.cartItems
    val subtotal = itemsList.sumOf { item ->
        item.price * item.quantity
    }
    val deliveryFee = if (itemsList.isNotEmpty()) 30 else 0
    val totalAmount = subtotal + deliveryFee
    val totalPoints = (totalAmount / 10).toInt()
    val isEligibleForReward = totalAmount >= 500
    val discountAmount = if (isEligibleForReward) 30 else 0
    val finalPayableAmount = totalAmount - discountAmount

    val remainder = totalAmount % 500
    val amountNeeded = if (remainder == 0 && totalAmount > 0) 0 else 500 - remainder

    Box(modifier = Modifier.fillMaxSize().background(DarkBackground)) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(CardBackground)
                            .border(2.dp, SurfaceBorder, CircleShape)
                            .clickable { navController.popBackStack() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowBackIos,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column {
                        Text("NEXA", color = GoldPrimary, fontSize = 12.sp,
                            fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                        Text("Luxury Cart", color = Color.White, fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold)
                    }
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(CardBackground)
                        .border(2.dp, SurfaceBorder, CircleShape)
                        .clickable {
                            navController.navigate("S1") {
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AddBusiness,
                        contentDescription = "Home Menu",
                        tint = GoldPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            if (itemsList.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Rounded.ShoppingBag, contentDescription = null,
                            tint = TextMuted.copy(alpha = 0.3f), modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Your Luxury Cart is Empty", color = TextMuted, fontSize = 16.sp,
                            fontWeight = FontWeight.Medium)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(itemsList, key = { it.id }) { item ->
                        LuxuryCartCard(
                            item = item,
                            onRemove = { itemsList.remove(item) },
                            onQuantityChange = { newQty ->
                                if (newQty > 0) item.quantity = newQty
                                else itemsList.remove(item)
                            }
                        )
                    }
                }
            }

            if (itemsList.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("⭐ نقاط ولاء NEXA VIP", color = GoldPrimary,
                                fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("$totalPoints نقطة ", color = GoldPrimary,
                                fontWeight = FontWeight.Black, fontSize = 15.sp)
                        }

                        val rewardText = if (isEligibleForReward) {
                            "🎉 مبروك! لقد تجاوزت 500 جنيه وتم تطبيق خصم الهدية (30 EGP)!"
                        } else {
                            "💡 تسوق بـ $amountNeeded EGP إضافية لتحصل على هدية الـ 30 جنيه!"
                        }

                        Text(
                            text = rewardText,
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (itemsList.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    border = BorderStroke(1.dp, SurfaceBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Subtotal", color = TextMuted)
                            Text("$subtotal EGP", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Delivery Fee", color = TextMuted)
                            Text(
                                "$deliveryFee EGP",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (isEligibleForReward) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "VIP Reward Discount",
                                    color = GoldPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text("-30 EGP", color = GoldPrimary, fontWeight = FontWeight.Bold)
                            }
                        }

                        HorizontalDivider(color = SurfaceBorder)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Amount", color = Color.White, fontWeight = FontWeight.Bold)
                            Text(
                                "$finalPayableAmount EGP",
                                color = GoldPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { navController.navigate("S4") },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
            ) {
                Text("PROCEED TO CHECKOUT", color = Color.Black, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("Continue Shopping", color = Color.White)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun LuxuryCartCard(item: CartItem, onRemove: () -> Unit, onQuantityChange: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(148.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = BorderStroke(3.dp, SurfaceBorder)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.clip(RoundedCornerShape(22.dp))
                    .width(130.dp).fillMaxHeight()
            ) {
                Image(
                    painter = painterResource(item.image),
                    contentDescription = null,
                    modifier = Modifier.width(130.dp).fillMaxHeight(),
                    contentScale = ContentScale.Crop,
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = item.name,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 1
                )

                Text(
                    text = "Size: ${item.size}",
                    color = TextMuted,
                    fontSize = 11.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(DarkBackground)
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "-",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onQuantityChange(item.quantity - 1) }
                        )
                        Text(
                            text = "${item.quantity}",
                            color = GoldPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "+",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onQuantityChange(item.quantity + 1) }
                        )
                    }

                    IconButton(
                        onClick = { onRemove() },
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFFF5252).copy(alpha = 0.15f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = "Delete Item",
                            tint = Color(0xFFFF5252),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Text(
                    text = "${item.price * item.quantity} EGP",
                    color = GoldPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}