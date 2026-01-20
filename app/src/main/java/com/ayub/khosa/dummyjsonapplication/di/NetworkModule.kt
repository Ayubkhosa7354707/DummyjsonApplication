package com.ayub.khosa.dummyjsonapplication.di


import com.ayub.khosa.dummyjsonapplication.data.repository.ProductRepositoryImpl
import com.ayub.khosa.dummyjsonapplication.domain.repo.ProductRepository
import com.ayub.khosa.dummyjsonapplication.productmodel.api.ApiService
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object NetworkModule {

//    @Provides
//    fun providesLoggingInterceptor(): HttpLoggingInterceptor {
//        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
//    }







    @Provides
    fun getRetrofit(): Retrofit {
        val BASE_URL = "https://dummyjson.com/"
        var client = OkHttpClient()
        var gson: Gson = GsonBuilder()
            .setLenient()
            .create()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()
    }
    @Provides
    fun provideRestApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
    @Provides
    @Singleton
    fun provideNetworkRepository(apiService: ApiService): ProductRepository =
          ProductRepositoryImpl(apiService = apiService)

}