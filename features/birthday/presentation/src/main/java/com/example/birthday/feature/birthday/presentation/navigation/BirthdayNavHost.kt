package com.example.birthday.feature.birthday.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.presentation.card.BirthdayScreen
import com.example.birthday.feature.birthday.presentation.connection.ConnectionScreen

@Composable
fun BirthdayNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ConnectionRoute.route,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        connectionScreen(navController)
        birthdayScreen()
    }
}

private fun NavGraphBuilder.connectionScreen(
    navController: NavController,
) {
    composable(ConnectionRoute.route) {
        ConnectionScreen(
            onConnected = { info: BirthdayInfo ->
                navController.navigate(
                    BirthdayRoute.createRoute(
                        name = info.name,
                        dobMillis = info.dobMillis,
                        theme = info.theme,
                    )
                )
            }
        )
    }
}

private fun NavGraphBuilder.birthdayScreen() {
    composable(
        route = BirthdayRoute.route,
        arguments = listOf(
            navArgument(BirthdayRoute.nameArg) {
                type = NavType.StringType
            },
            navArgument(BirthdayRoute.dobArg) {
                type = NavType.LongType
            },
            navArgument(BirthdayRoute.themeArg) {
                type = NavType.StringType
            },
        )
    ) {
        BirthdayScreen()
    }
}