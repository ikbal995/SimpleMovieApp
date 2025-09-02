package ikbal.mulalic.simplemovieapp.movielist

import ikbal.mulalic.data.remote.NetworkState
import ikbal.mulalic.data.ui.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieListRepository {
    suspend fun getNowPlayingMovies(page: Int): Flow<NetworkState<Movie>>
}