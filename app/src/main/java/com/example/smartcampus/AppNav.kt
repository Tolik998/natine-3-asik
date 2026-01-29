package com.example.smartcampus

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smartcampus.ui.AssignAccessScreen
import com.example.smartcampus.ui.FacilitiesScreen
import com.example.smartcampus.ui.PeopleScreen
import com.example.smartcampus.ui.PersonDetailsScreen

@Composable
fun AppNav(viewModel: CampusViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "people"
    ) {

        composable("people") {
            PeopleScreen(
                viewModel = viewModel,
                onPersonClick = { person ->
                    navController.navigate("details/${person.id}")
                },
                onFacilitiesClick = {
                    navController.navigate("facilities")
                }
            )
        }

        composable(
            route = "details/{personId}",
            arguments = listOf(navArgument("personId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("personId") ?: 0

            PersonDetailsScreen(
                viewModel = viewModel,
                personId = id,
                onBack = { navController.popBackStack() },
                onAssignAccess = { navController.navigate("assign/$id") }
            )
        }

        composable("facilities") {
            FacilitiesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "assign/{personId}",
            arguments = listOf(navArgument("personId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("personId") ?: 0

            AssignAccessScreen(
                viewModel = viewModel,
                personId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
