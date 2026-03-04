package com.example.architechturestartercode.presentation.allmovies.presenter

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AllMoviesViewModel(application: Application) : ViewModel() {

    private val moviesRepository = MoviesRepository(application)

    private val _uiState =
        MutableStateFlow<AllMoviesUiState>(AllMoviesUiState.Loading)
    val uiState: StateFlow<AllMoviesUiState> = _uiState

    private val _addToFavState =
        MutableStateFlow<AddToFavState>(AddToFavState.Idle)
    val addToFavState: StateFlow<AddToFavState> = _addToFavState

    init {
        getAllMovies()
    }

    fun getAllMovies() {
        viewModelScope.launch {
            _uiState.value = AllMoviesUiState.Loading

            moviesRepository.getAllMovies()
                .onSuccess { movies ->
                    _uiState.value = AllMoviesUiState.Success(movies?:emptyList())
                }
                .onFailure { e ->
                    _uiState.value =
                        AllMoviesUiState.Error(
                            e.message ?: "Unknown error"
                        )
                }
        }
    }

    fun addToFavourite(movie: Movie) {
        viewModelScope.launch {
            try {
                moviesRepository.insertMovieToFav(movie)
                _addToFavState.value = AddToFavState.Success
            } catch (e: Exception) {
                _addToFavState.value =
                    AddToFavState.Error(
                        e.message ?: "Failed to add to favorites"
                    )
            }
        }
    }

    fun resetAddToFavState() {
        _addToFavState.value = AddToFavState.Idle
    }
}

@Suppress("UNCHECKED_CAST")
class AllMoviesViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AllMoviesViewModel(application) as T
    }
}