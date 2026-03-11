package com.example.sanvikaorna_jewlarycollection.data.repository

import com.example.sanvikaorna_jewlarycollection.data.model.Product
import com.google.firebase.firestore.FirebaseFirestore

class ProductRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getProducts(callback: (List<Product>) -> Unit) {

        db.collection("products")
            .get()
            .addOnSuccessListener { result ->
                val list = mutableListOf<Product>()
                for (doc in result.documents) {
                    val product = doc.toObject(Product::class.java)
                    println("FirebaseData -> ${doc.data}")
                    product?.id = doc.id
                    product?.let { list.add(it) }
                }
                callback(list)
            }.addOnFailureListener {
                it.printStackTrace()
            }
    }
}