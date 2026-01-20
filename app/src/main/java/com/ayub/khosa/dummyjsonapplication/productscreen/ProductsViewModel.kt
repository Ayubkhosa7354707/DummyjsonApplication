package com.ayub.khosa.dummyjsonapplication.productscreen

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.dummyjsonapplication.data.repository.ProductRepositoryImpl
import com.ayub.khosa.dummyjsonapplication.domain.model.ProductModel
import com.ayub.khosa.dummyjsonapplication.utils.PrintLogs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val repository: ProductRepositoryImpl,
) : ViewModel() {




    private val _product = MutableLiveData<ProductModel>()
    val product: LiveData<ProductModel>
        get() = _product



    init {

        PrintLogs.printInfo("ProductsViewModel init ")
        _product.value =  ProductModel()
        val randomInt = (1..100).random()
        getSingleProductByIdFromApi(randomInt)
    }


    fun getProduct() {
        _product.value =  ProductModel()
        viewModelScope.launch {
            try {
                var response = repository.getProduct()
                 PrintLogs.printInfo("getProduct response -> " + response.toString())

                _product.value =  response
            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("Network exception: ${e.message}")
            }
        }
    }

    fun getSingleProductByIdFromApi(productId: Int){
        _product.value =  ProductModel()
        viewModelScope.launch {
            try {
                var response = repository.getSingleProductByIdFromApi(productId)
                PrintLogs.printInfo("getSingleProductByIdFromApi response -> " + response.toString())

                _product.value =  response
            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("Network exception: ${e.message}")
            }
        }
    }
}