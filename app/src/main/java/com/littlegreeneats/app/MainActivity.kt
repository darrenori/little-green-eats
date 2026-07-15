package com.littlegreeneats.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.littlegreeneats.app.ui.screens.BasketScreen
import com.littlegreeneats.app.ui.screens.EateryScreen
import com.littlegreeneats.app.ui.screens.HomeScreen
import com.littlegreeneats.app.ui.screens.ImpactScreen
import com.littlegreeneats.app.ui.screens.InsightsScreen
import com.littlegreeneats.app.ui.screens.NotificationsScreen
import com.littlegreeneats.app.ui.screens.OnboardingScreen
import com.littlegreeneats.app.ui.screens.OrdersScreen
import com.littlegreeneats.app.ui.screens.ProfileScreen
import com.littlegreeneats.app.ui.theme.LittleGreenEatsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LgeRoot()
        }
    }
}

@Composable
fun LgeRoot() {
    val vm: AppViewModel = viewModel()
    val dark = when (vm.themeMode) {
        "light" -> false
        "dark" -> true
        else -> isSystemInDarkTheme()
    }
    LittleGreenEatsTheme(darkTheme = dark) {
        if (!vm.loaded) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(
                    Icons.Default.Eco, null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(64.dp)
                )
            }
        } else {
            LgeApp(vm)
        }
    }
}

private data class Tab(val route: String, val label: String, val icon: @Composable () -> Unit)

@Composable
fun LgeApp(vm: AppViewModel) {
    val nav = rememberNavController()

    val tabs = listOf(
        Tab("home", "Browse") { Icon(Icons.Default.Storefront, null) },
        Tab("orders", "Bookings") { Icon(Icons.Default.ReceiptLong, null) },
        Tab("impact", "Impact") { Icon(Icons.Default.Eco, null) },
        Tab("profile", "Profile") { Icon(Icons.Default.Person, null) }
    )

    val backStack by nav.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in tabs.map { it.route }) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                nav.navigate(tab.route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = tab.icon,
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = if (vm.onboarded) "home" else "onboarding",
            modifier = Modifier.padding(padding)
        ) {
            composable("onboarding") {
                OnboardingScreen(vm) {
                    nav.navigate("home") { popUpTo("onboarding") { inclusive = true } }
                }
            }
            composable("home") {
                HomeScreen(
                    vm,
                    onOpenEatery = { nav.navigate("eatery/$it") },
                    onOpenNotifications = { nav.navigate("notifications") }
                )
            }
            composable("eatery/{id}") { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                EateryScreen(
                    vm, id,
                    onBack = { nav.popBackStack() },
                    onCheckout = { nav.navigate("basket") }
                )
            }
            composable("basket") {
                BasketScreen(
                    vm,
                    onBack = { nav.popBackStack() },
                    onBooked = {
                        nav.navigate("orders") { popUpTo("home") }
                    }
                )
            }
            composable("orders") { OrdersScreen(vm) }
            composable("impact") { ImpactScreen(vm) }
            composable("profile") {
                ProfileScreen(
                    vm,
                    onOpenInsights = { nav.navigate("insights") },
                    onSignedOut = {
                        nav.navigate("onboarding") { popUpTo(0) }
                    }
                )
            }
            composable("notifications") {
                NotificationsScreen(onBack = { nav.popBackStack() })
            }
            composable("insights") {
                InsightsScreen(onBack = { nav.popBackStack() })
            }
        }
    }
}
