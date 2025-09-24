package ikbal.mulalic.simplemovieapp.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ikbal.mulalic.data.remote.NetworkState
import ikbal.mulalic.data.ui.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val movieListRepository: MovieListRepository
) : ViewModel() {

    private val _dummyMovieList = MutableStateFlow<NetworkState<Movie>>(NetworkState.Loading)
    val dummyMovieList: StateFlow<NetworkState<Movie>> = _dummyMovieList.asStateFlow()

    init {
        viewModelScope.launch {
            val movies = movieListRepository.getNowPlayingMovies(1)
            movies.collect {
                _dummyMovieList.value = it
                Timber.e("TEST123 viewmodel collecting list")
            }
        }
    }
}