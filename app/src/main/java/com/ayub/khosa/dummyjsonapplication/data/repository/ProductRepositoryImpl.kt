package com.ayub.khosa.dummyjsonapplication.data.repository

import com.ayub.khosa.dummyjsonapplication.domain.model.ProductModel
import com.ayub.khosa.dummyjsonapplication.domain.repo.ProductRepository
import com.ayub.khosa.dummyjsonapplication.productmodel.api.ApiService
import com.ayub.khosa.dummyjsonapplication.utils.PrintLogs
import okhttp3.OkHttpClient
import okhttp3.Request
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(apiService: ApiService) : ProductRepository {
    var apiService: ApiService=apiService

    init {
        this.apiService = apiService
    }

    override suspend fun getProduct( ): ProductModel {

//        val url = "https://dummyjson.com/products/1"
//        val client = OkHttpClient()
//        val request = Request.Builder()
//            .url(url)
//            .build()
//        var response = client.newCall(request).execute()
//        val responseBody = response.body?.string()
//
//        PrintLogs.printInfo("response -> " + responseBody)

        val productModel = apiService.getProduct()

        PrintLogs.printInfo("ProductRepositoryImpl productModel -> " + productModel.toString())
        return  productModel

    }

    override suspend fun getSingleProductByIdFromApi(productId: Int): ProductModel {
        val productModel = apiService.getSingleProductByIdFromApi(productId)
        PrintLogs.printInfo("ProductRepositoryImpl productModel -> " + productModel.toString())
        return  productModel
    }

}