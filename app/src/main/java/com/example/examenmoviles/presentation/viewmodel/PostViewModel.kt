package com.example.examenmoviles.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examenmoviles.Data.Model.CharacterDto
import com.example.examenmoviles.Data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = PostRepository()

    private val _products = MutableStateFlow<List<CharacterDto>>(emptyList())
    val products: StateFlow<List<CharacterDto>> = _products

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            _products.value = repository.getCharacters()
        }
    }
}