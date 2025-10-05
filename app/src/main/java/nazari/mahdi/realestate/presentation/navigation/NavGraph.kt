package nazari.mahdi.realestate.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import nazari.mahdi.realestate.presentation.feature.details.DetailScreen
import nazari.mahdi.realestate.presentation.feature.details.DetailsViewModel
import nazari.mahdi.realestate.presentation.feature.list.ListingsScreen
import nazari.mahdi.realestate.presentation.feature.list.ListingsViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController, Destinations.Listings) {
        composable<Destinations.Listings> {
            val vm = hiltViewModel<ListingsViewModel>()
            ListingsScreen(vm) { id ->
                navController.navigate(Destinations.Details(id))
            }
        }

        composable<Destinations.Details> { backStackEntry ->
            val vm = hiltViewModel<DetailsViewModel>()
            DetailScreen(vm) {
                navController.popBackStack()
            }
        }
    }
}