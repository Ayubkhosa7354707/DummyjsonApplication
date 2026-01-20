package com.ayub.khosa.dummyjsonapplication.domain.repo

import com.ayub.khosa.dummyjsonapplication.domain.model.ProductModel

interface ProductRepository {


    suspend fun getProduct(): ProductModel
    suspend fun getSingleProductByIdFromApi(productId: Int): ProductModel
}