package com.wannabet.app.core.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

private data class BottomNavItem(
    val label: String,
    val route: String,
    val icon: ImageVector
)

@Composable
fun WannaBetNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomItems = listOf(
        BottomNavItem("Gry", WannaBetRoute.Games.route, Icons.Default.Home),
        BottomNavItem("Historia", WannaBetRoute.History.route, Icons.Default.DateRange),
        BottomNavItem("Znajomi", WannaBetRoute.Friends.route, Icons.Default.Person),
        BottomNavItem("Profil", WannaBetRoute.Profile.route, Icons.Default.Person)
    )

    // Pokazujemy dolny pasek tylko na 4 głównych ekranach
    val showBottomBar = bottomItems.any { item ->
        currentDestination?.hierarchy?.any { it.route == item.route } == true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            if (currentDestination?.route == WannaBetRoute.Games.route) {
                FloatingActionButton(
                    onClick = { navController.navigate(WannaBetRoute.CreateRoom.route) }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Nowa gra")
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = WannaBetRoute.Games.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // lobby
            composable(WannaBetRoute.Games.route) {
                PlaceholderScreen(
                    title = "Twoje Gry",
                    subtitle = "Lista aktywnych pokojów imprezowych",
                    primaryButtonText = "Dołącz kodem QR",
                    onPrimaryClick = { navController.navigate(WannaBetRoute.JoinRoom.route) },
                    secondaryButtonText = "Otwórz przykładowy pokój",
                    onSecondaryClick = {
                        navController.navigate(WannaBetRoute.BetFeed.createRoute("ROOM-123"))
                    }
                )
            }

            // historia
            composable(WannaBetRoute.History.route) {
                PlaceholderScreen(
                    title = "Historia Zakładów",
                    subtitle = "Rozliczone zakłady i statystyki wygranych"
                )
            }

            // znajomi
            composable(WannaBetRoute.Friends.route) {
                PlaceholderScreen(
                    title = "Znajomi",
                    subtitle = "Twoja ekipa i zaproszenia"
                )
            }

            // profil
            composable(WannaBetRoute.Profile.route) {
                PlaceholderScreen(
                    title = "Profil Gracza",
                    subtitle = "Nick, avatar i ustawienia konta"
                )
            }

            // tworzeni pokoju
            composable(WannaBetRoute.CreateRoom.route) {
                PlaceholderScreen(
                    title = "Stwórz Nowy Pokój",
                    subtitle = "Nazwa imprezy, waluta (żetony/szoty) i limit czasu",
                    primaryButtonText = "Utwórz i przejdź do gry",
                    onPrimaryClick = {
                        navController.navigate(WannaBetRoute.BetFeed.createRoute("NEW-ROOM")) {
                            popUpTo(WannaBetRoute.Games.route)
                        }
                    },
                    secondaryButtonText = "Wróć",
                    onSecondaryClick = { navController.popBackStack() }
                )
            }

            // dolaczanie
            composable(WannaBetRoute.JoinRoom.route) {
                PlaceholderScreen(
                    title = "Dołącz do Gry",
                    subtitle = "Wpisz 6-znakowy kod lub zeskanuj kod QR",
                    primaryButtonText = "Wejdź do pokoju",
                    onPrimaryClick = {
                        navController.navigate(WannaBetRoute.BetFeed.createRoute("JOINED-ROOM")) {
                            popUpTo(WannaBetRoute.Games.route)
                        }
                    },
                    secondaryButtonText = "Wróć",
                    onSecondaryClick = { navController.popBackStack() }
                )
            }

            // zaklady w pokoju
            composable(WannaBetRoute.BetFeed.route) { backStackEntry ->
                val roomId = backStackEntry.arguments?.getString("roomId") ?: "BRAK"
                PlaceholderScreen(
                    title = "Pokój: $roomId",
                    subtitle = "Aktywne zakłady, głosowanie i rozstrzyganie (tu dodac logike)",
                    primaryButtonText = "Opuść pokój",
                    onPrimaryClick = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(
    title: String,
    subtitle: String,
    primaryButtonText: String? = null,
    onPrimaryClick: () -> Unit = {},
    secondaryButtonText: String? = null,
    onSecondaryClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = subtitle, style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(24.dp))

        if (primaryButtonText != null) {
            Button(onClick = onPrimaryClick) {
                Text(primaryButtonText)
            }
        }
        if (secondaryButtonText != null) {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(onClick = onSecondaryClick) {
                Text(secondaryButtonText)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WannaBetNavHostPreview() {
    WannaBetNavHost()
}