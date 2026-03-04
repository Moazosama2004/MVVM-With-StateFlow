package com.example.architechturestartercode.presentation.allmovies.presenter

sealed interface AddToFavState {
    data object Idle : AddToFavState
    data object Success : AddToFavState
    data class Error(val message: String) : AddToFavState
}