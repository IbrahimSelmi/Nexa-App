package com.example.sss

import android.R.attr.order
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.n7.NexaProduct
import com.example.sss.ui.theme.Alerts
import com.example.sss.ui.theme.Menu
import com.example.n7.S3
import com.example.sss.ui.theme.Profile
import com.example.sss.ui.theme.S1
//import com.nexa.app.ui.n7.S5
//import com.nexa.app.ui.screens.S6
//import com.nexa.app.ui.screens.S7
import com.nexa.app.ui.sss.CheckoutScreen
import com.nexa.app.ui.sss.Pay
import com.nexa.app.ui.sss.S4
import com.nexa.app.ui.sss.order

@Composable
fun App() {
    val navController = rememberNavController()
    var globalUserName by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = "S1"
    ) {
        composable("S1") {
            S1(navController = navController)
        }
        composable("S2/{productId}") { backStackEntry ->
            val idString = backStackEntry.arguments?.getString("productId")
            val productId = idString?.toIntOrNull() ?: 1
            S2(navController = navController, productId = productId)
        }

        composable(route = "S8/{name}/{age}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val age = backStackEntry.arguments?.getString("age") ?: ""

        }

        composable("S3") {
            S3(navController = navController)
        }
        composable("CheckoutScreen") {
            CheckoutScreen(navController = navController)
        }

        // المفضلة
        composable("FavoritesScreen") {
            FavoritesScreen(navController = navController)
        }

        // البروفايل
        composable(route = "Profile") {
            Profile(
                navController = navController,
                userName = globalUserName,
                userEmail = if (globalUserName.isNotBlank()) "${globalUserName.lowercase().replace(" ", ".")}@nexa.app" else "nexa@app.com"
            )
        }

        // الإشعارات
        composable("Alerts") {
            Alerts(navController = navController)
        }
        composable("order") {
            order(navController = navController)
        }

        // شاشة المنيو
        composable(route = "Menu") {
            val allProductsList = listOf(
                NexaProduct(1, R.drawable.ju3, listOf(R.drawable.ju3, R.drawable.ju1, R.drawable.ju2), "Supreme Juice", "Drinks 🥤", 180, "4.9"),
                NexaProduct(2, R.drawable.ju3, listOf(R.drawable.ju1, R.drawable.ju2, R.drawable.ju3), "Supreme Juice", "Drinks 🥤", 180, "4.9"),
                NexaProduct(3, R.drawable.burger2, listOf(R.drawable.burger3, R.drawable.burger2, R.drawable.burger), "Double Truffle Burger", "Burgers 🍔", 150, "4.8"),
                NexaProduct(4, R.drawable.c2, listOf(R.drawable.c2, R.drawable.c1, R.drawable.sticars), "Supreme Cake", "Desserts 🍰", 180, "4.9"),
                NexaProduct(6, R.drawable.ju3, listOf(R.drawable.ju2, R.drawable.ju3, R.drawable.ju1), "Supreme Juice", "Drinks 🥤", 180, "4.9"),
                NexaProduct(7, R.drawable.sh2, listOf(R.drawable.sh2, R.drawable.sh1), "Supreme Shoarma", "Burgers 🍔", 180, "4.9"),
                NexaProduct(9, R.drawable.c4, listOf(R.drawable.c4, R.drawable.ju2, R.drawable.c1), "Nexa Special Mojito", "Desserts 🍰", 45, "4.9")
            )

            Menu(
                navController = navController,
                allProducts = allProductsList
            )
        }
        composable("S4") {
            S4(navController = navController)
        }
        composable("Pay") {
           Pay(navController = navController)
        }

    }
}