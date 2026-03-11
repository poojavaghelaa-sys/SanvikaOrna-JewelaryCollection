package com.example.sanvikaorna_jewlarycollection.data.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.sanvikaorna_jewlarycollection.data.model.Product
import com.example.sanvikaorna_jewlarycollection.data.repository.ProductRepository

class ProductViewModel : ViewModel() {
    private val repository = ProductRepository()
    val products = MutableLiveData<List<Product>>()

    fun fetchProducts() {
        repository.getProducts {
            products.postValue(it)
        }
    }
}