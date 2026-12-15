package com.example.soundin.ui.screens

import android.R
import android.net.http.SslCertificate.saveState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.savedstate.savedState
import com.example.soundin.models.Playlist
import com.example.soundin.ui.components.BottomNavigationBar
import com.example.soundin.ui.navigation.SoundInRoutes
import com.example.soundin.viewModel.UserSessionViewModel

@Composable
fun MainScreen(
    sessionViewModel: UserSessionViewModel,
    onLogout: () -> Unit,
    onNavigateToPlaylistDetail: (Playlist) -> Unit
) {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }

                }
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = SoundInRoutes.LIBRARY,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(SoundInRoutes.LIBRARY) { LibraryScreen(
                onNavigateToPlaylistDetail = onNavigateToPlaylistDetail
            ) }
            composable(SoundInRoutes.SEARCH) { SearchScreen(
                onNavigateToPlaylistDetail = onNavigateToPlaylistDetail
            ) }
            composable(SoundInRoutes.PROFILE) {
                ProfileScreen(
                    sessionViewModel = sessionViewModel,
                    onLogout = onLogout
                )
            }
        }
    }
}