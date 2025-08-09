package dennis.kariuki.milk_collectors.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import dennis.kariuki.milk_collectors.ui.FieldOfficerLoginScreen
import dennis.kariuki.milk_collectors.ui.FarmerScanScreen
import dennis.kariuki.milk_collectors.utils.SessionManager

@Composable
fun NavGraph(navController: NavHostController) {
    val startDestination = if (SessionManager.isLoggedIn(navController.context)) {
        "farmerScan"
    } else {
        "fieldOfficerLogin"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("fieldOfficerLogin") {
            FieldOfficerLoginScreen(navController)
        }
        composable("farmerScan") {
            FarmerScanScreen(navController)
        }
    }
}