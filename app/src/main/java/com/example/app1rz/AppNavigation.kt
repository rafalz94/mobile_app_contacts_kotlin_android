package com.example.app1rz

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// ── Definicja tras nawigacji ──────────────────────────────────────────────────

sealed class Screen(val route: String) {
    object ContactList : Screen("contacts")
    object ContactDetails : Screen("contact_details/{index}") {
        fun createRoute(index: Int) = "contact_details/$index"
    }
}

// ── NavHost – główny host nawigacji ──────────────────────────────────────────

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.ContactList.route
    ) {
        // ── Ekran listy kontaktów ────────────────────────────────────────────
        composable(Screen.ContactList.route) {
            ContactsScreen(
                onContactClick = { index ->
                    navController.navigate(Screen.ContactDetails.createRoute(index))
                }
            )
        }

        // ── Ekran szczegółów kontaktu ────────────────────────────────────────
        composable(
            route = Screen.ContactDetails.route,
            arguments = listOf(
                navArgument("index") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            val contact = sampleContactList.getOrNull(index)
            if (contact != null) {
                ContactDetailsScreen(
                    contact = contact,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
