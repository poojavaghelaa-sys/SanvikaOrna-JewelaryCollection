package com.example.sanvikaorna_jewlarycollection.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.sanvikaorna_jewlarycollection.R
import com.example.sanvikaorna_jewlarycollection.data.viewmodel.ProductViewModel
import com.example.sanvikaorna_jewlarycollection.databinding.ActivityMainBinding
import com.example.sanvikaorna_jewlarycollection.ui.adapter.ProductAdapter
import com.google.firebase.FirebaseApp
import kotlin.getValue

class MainActivity : AppCompatActivity() {

    private val mBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContentView(mBinding.root)

        adapter = ProductAdapter(emptyList()) {}

        mBinding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        mBinding.recyclerView.adapter = adapter

        viewModel.products.observe(this) {
            adapter.updateData(it)
        }

        viewModel.fetchProducts()
    }
}