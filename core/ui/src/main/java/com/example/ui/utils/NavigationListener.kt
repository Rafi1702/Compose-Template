package com.example.ui.utils

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.navigation.NavController
import androidx.navigation.NavHostController

@Composable
fun NavigationListener(
    navController: NavHostController,
    tag: String,
    onNavigationChange: ((Boolean) -> Unit)? = null
) {

    val currentCallback by rememberUpdatedState(onNavigationChange)

    DisposableEffect(Unit) {
        val listener = NavController.OnDestinationChangedListener { controller, destination, _ ->
            val previousRoute = controller.previousBackStackEntry?.destination?.route
            Log.d(
                "[NAVIGATION]",
                """
                       CURRENT_DESTINATION: ${tag.uppercase()}_${controller.currentDestination}
                       CURRENT_BACKSTACK_ENTRY: ${controller.currentBackStackEntry}                    
                       DESTINATION: ${destination.route}
                """.trimIndent()
            )

            currentCallback?.invoke(previousRoute != destination.route)
        }
        navController.addOnDestinationChangedListener(listener)


        onDispose { navController.removeOnDestinationChangedListener(listener) }
    }
}