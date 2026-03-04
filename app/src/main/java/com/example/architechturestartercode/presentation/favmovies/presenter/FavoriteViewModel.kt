package com.example.architechturestartercode.presentation.favmovies.presenter

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val moviesRepository = MoviesRepository(application)

    val favoriteUiState: LiveData<FavoriteUiState> = moviesRepository.getAllFavMovies()
        .map { movies -> FavoriteUiState.Success(movies) as FavoriteUiState }
        .onStart { emit(FavoriteUiState.Loading) }
        .catch { emit(FavoriteUiState.Error(it.message ?: "An error occurred")) }
        .asLiveData()

    fun deleteMovieFromFav(movie: Movie) {
        viewModelScope.launch {
            moviesRepository.deleteMovieFromFav(movie)
        }
    }
}
