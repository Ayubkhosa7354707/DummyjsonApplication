package com.ayub.khosa.dummyjsonapplication.productmodel.api

import com.ayub.khosa.dummyjsonapplication.domain.model.ProductModel
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @GET("products/1")
    suspend fun getProduct(): ProductModel

    @GET("products/{id}")
    suspend fun getSingleProductByIdFromApi(@Path("id") productId: Int): ProductModel
}