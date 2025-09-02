package ikbal.mulalic.simplemovieapp.movielist

import ikbal.mulalic.data.remote.NetworkState
import ikbal.mulalic.data.remote.datasource.GetNowPlayingMoviesDataSource
import ikbal.mulalic.data.ui.model.Movie
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieListRepositoryImpl @Inject constructor(
    private val getNowPlayingMoviesDataSource: GetNowPlayingMoviesDataSource
) : MovieListRepository {
    override suspend fun getNowPlayingMovies(page: Int): Flow<NetworkState<Movie>> =
        getNowPlayingMoviesDataSource.fetch(page)
}