package ikbal.mulalic.data.remote.datasource

import ikbal.mulalic.data.remote.ApiService
import ikbal.mulalic.data.remote.NetworkState
import ikbal.mulalic.data.remote.model.toUiModel
import ikbal.mulalic.data.ui.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import timber.log.Timber
import javax.inject.Inject

class GetNowPlayingMoviesDataSource @Inject constructor(private val apiService: ApiService) :
    DataSource<Int, Movie>() {
    override suspend fun fetch(requestModel: Int): Flow<NetworkState<Movie>> = flow {
        emit(NetworkState.Loading)
            emit(NetworkState.Success(apiService.getNowPlayingMovies(requestModel).toUiModel()))
            Timber.e("TEST123 from datasource: ${apiService.getNowPlayingMovies(requestModel)}")
    }.catch { exception ->
        Timber.e("TEST123 uhvatio exception ${exception.message}")
        emit(NetworkState.Error(exception)) }
}