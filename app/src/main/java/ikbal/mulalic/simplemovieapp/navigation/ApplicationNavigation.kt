package ikbal.mulalic.simplemovieapp.navigation

import androidx.compose.runtime.Composable

@Composable
fun ApplicationNavigation() {

}

sealed class MainScreen(val route: String) {
    object MovieListScreen : MainScreen("movie_list_screen")
    class ActorDetailsScreen(actorId: String) : MainScreen("actor_details_screen_$actorId")
    class MovieDetailsScreen(movieId: String) : MainScreen("movie_details_screen_$movieId")
}