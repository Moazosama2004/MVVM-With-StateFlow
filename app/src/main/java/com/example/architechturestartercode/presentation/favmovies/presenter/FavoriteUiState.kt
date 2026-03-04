package com.example.architechturestartercode.presentation.favmovies.presenter

import com.example.architechturestartercode.data.movie.model.Movie

sealed interface FavoriteUiState {
    data object Loading : FavoriteUiState
    data class Success(val movies: List<Movie>) : FavoriteUiState
    data class Error(val message: String) : FavoriteUiState
}
