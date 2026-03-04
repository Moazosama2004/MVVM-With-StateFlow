package com.example.architechturestartercode.presentation.allmovies.presenter

import com.example.architechturestartercode.data.movie.model.Movie

sealed interface AllMoviesUiState {
    data object Loading : AllMoviesUiState
    data class Success(val movies: List<Movie>) : AllMoviesUiState
    data class Error(val message: String) : AllMoviesUiState
}