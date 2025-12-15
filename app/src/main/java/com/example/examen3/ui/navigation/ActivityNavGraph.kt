package com.example.examen3.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.examen3.ui.add_activity.AddActivityScreen
import com.example.examen3.ui.edit_activity.EditActivityScreen
import com.example.examen3.ui.home.HomeScreen
import com.example.examen3.ui.settings.SettingsScreen

interface NavigationDestination {
    val route: String
}

object HomeDestination : NavigationDestination {
    override val route = "home"
}

object AddActivityDestination : NavigationDestination {
    override val route = "add_activity"
}

object EditActivityDestination : NavigationDestination {
    override val route = "edit_activity"
    const val activityIdArg = "activityId"
    val routeWithArgs = "$route/{$activityIdArg}"
}

object SettingsDestination : NavigationDestination {
    override val route = "settings"
}

@Composable
fun ActivityNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {
        composable(route = HomeDestination.route) {
            HomeScreen(
                onAddActivity = { navController.navigate(AddActivityDestination.route) },
                onEditActivity = { navController.navigate("${EditActivityDestination.route}/$it") }
            )
        }
        composable(route = AddActivityDestination.route) {
            AddActivityScreen(
                onSave = { navController.popBackStack() }
            )
        }
        composable(
            route = EditActivityDestination.routeWithArgs,
            arguments = listOf(navArgument(EditActivityDestination.activityIdArg) {
                type = NavType.IntType
            })
        ) {
            EditActivityScreen(
                onSave = { navController.popBackStack() },
                onDelete = { navController.popBackStack() }
            )
        }
        composable(route = SettingsDestination.route) {
            SettingsScreen()
        }
    }
}