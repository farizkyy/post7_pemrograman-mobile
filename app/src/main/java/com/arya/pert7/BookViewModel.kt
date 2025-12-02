package com.arya.pert7

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BookViewModel : ViewModel() {

    val books = MutableLiveData<List<Book>>()

    fun loadBooks() {
        ApiClient.instance.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                books.value = response.body()
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                books.value = emptyList()
            }
        })
    }
}