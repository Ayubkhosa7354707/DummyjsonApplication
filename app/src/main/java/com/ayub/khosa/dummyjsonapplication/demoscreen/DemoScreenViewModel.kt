package com.ayub.khosa.dummyjsonapplication.demoscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.dummyjsonapplication.utils.PrintLogs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request


class DemoScreenViewModel() : ViewModel() {


    init {
        PrintLogs.printInfo("DemoScreenViewModel init")

    }

    fun postUserData(url: String) {

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val client = OkHttpClient()
                val request = Request.Builder()
                    .url(url)
                    .build()
                val response = client.newCall(request).execute()
                val responseBody = response.body?.string()

                PrintLogs.printInfo("response -> " + responseBody)


            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("Network exception: ${e.message}")
            }


        }


    }


}