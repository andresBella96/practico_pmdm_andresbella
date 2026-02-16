package com.example.app_andresbella.data.repository


import com.example.app_andresbella.data.model.ItemDto
import com.example.app_andresbella.data.remote.ApiService

class MainRepository(private val api: ApiService) {
    suspend fun getProducts(page: Int = 1): List<ItemDto> =
        api.getProducts(page).results
}