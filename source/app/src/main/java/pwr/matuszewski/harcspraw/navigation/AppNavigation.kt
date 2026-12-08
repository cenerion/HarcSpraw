package pwr.matuszewski.harcspraw.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import pwr.matuszewski.harcspraw.views.BadgeDetailsView
import pwr.matuszewski.harcspraw.views.MainScreen
import pwr.matuszewski.harcspraw.views.ObtainedBadgeDetailsView
import pwr.matuszewski.harcspraw.views.StartChallangeView

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.MainScreen
    ) {
        composable<Routes.MainScreen> { MainScreen(navController)}
        composable<Routes.BadgeDetails> {BadgeDetailsView(navController)}
        composable<Routes.ObtainedBadgeDetails> { ObtainedBadgeDetailsView() }
        composable<Routes.StartChallange> { StartChallangeView() }
    }
}

object Routes {
    @Serializable
    object MainScreen

    @Serializable
    object BadgeDetails

    @Serializable
    object ObtainedBadgeDetails

    @Serializable
    object StartChallange

}
