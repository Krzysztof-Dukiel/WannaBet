package com.wannabet.app.core.navigation

sealed class WannaBetRoute(val route: String) {
    // 4 główne zakładki z dolnego paska
    data object Games : WannaBetRoute("games")
    data object History : WannaBetRoute("history")
    data object Friends : WannaBetRoute("friends")
    data object Profile : WannaBetRoute("profile")

    // ekrany dodatkowe
    data object CreateRoom : WannaBetRoute("create_room")
    data object JoinRoom : WannaBetRoute("join_room")
    data object BetFeed : WannaBetRoute("bet_feed/{roomId}") {
        fun createRoute(roomId: String) = "bet_feed/$roomId"
    }
}
