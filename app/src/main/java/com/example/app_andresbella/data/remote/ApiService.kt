package com.example.app_andresbella.data.remote

import com.example.app_andresbella.data.model.PagedResponse
import com.example.app_andresbella.data.model.ItemDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("products")
    suspend fun getProducts(
        @Query("page") page: Int = 1,
    ): PagedResponse<ItemDto>

}