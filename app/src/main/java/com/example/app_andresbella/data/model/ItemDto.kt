package com.example.app_andresbella.data.model

data class ItemDto(

    val _id: String,
    val price: Double,
    val name: String,
    val description: String,
    val image: String,
    val active: Boolean,
    val category: String

)