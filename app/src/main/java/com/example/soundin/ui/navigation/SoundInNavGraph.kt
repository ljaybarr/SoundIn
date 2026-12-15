package com.example.soundin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.soundin.ui.screens.LoginScreen
import com.example.soundin.ui.screens.MainScreen
import com.example.soundin.ui.screens.PlaylistDetailScreen
import com.example.soundin.ui.screens.RegisterScreen
import com.example.soundin.viewModel.UserSessionViewModel

@Composable
fun SoundInNavGraph(
    navController: NavHostController,
    sessionViewModel: UserSessionViewModel
) {
    NavHost(
        navController = navController,
        startDestination = SoundInRoutes.LOGIN
    ) {
        composable(SoundInRoutes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(SoundInRoutes.REGISTER)
                },
                sessionViewModel = sessionViewModel,
                onLoginSuccess = {
                    navController.navigate(SoundInRoutes.MAIN)
                }
            )
        }
        composable(SoundInRoutes.REGISTER) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.navigate(SoundInRoutes.LOGIN) {
                        popUpTo(SoundInRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(SoundInRoutes.MAIN) {
            MainScreen(
                sessionViewModel = sessionViewModel,
                onLogout = {
                    sessionViewModel.logout()
                    navController.navigate(SoundInRoutes.LOGIN){
                        popUpTo(SoundInRoutes.MAIN) {inclusive = true}
                    }
                },
                onNavigateToPlaylistDetail = {playlist ->
                    navController.navigate("playlistDetail/${playlist.id}")
                }
            )
        }
        composable(
            SoundInRoutes.PLAYLIST_DETAIL,
            arguments = listOf(navArgument("playlistId") { type = NavType.IntType })
        )
        { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getInt("playlistId") ?: 0
            PlaylistDetailScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}