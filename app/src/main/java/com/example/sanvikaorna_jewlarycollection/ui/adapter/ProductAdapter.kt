package com.example.sanvikaorna_jewlarycollection.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sanvikaorna_jewlarycollection.data.model.Product
import com.example.sanvikaorna_jewlarycollection.databinding.ItemProductBinding

class ProductAdapter(
    private var list: List<Product>,
    private val onClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val product = list[position]

        holder.binding.title.text = product.title
        holder.binding.price.text = "₹${product.price}"

        Glide.with(holder.itemView)
            .load(product.image)
            .into(holder.binding.image)

        holder.itemView.setOnClickListener {
            onClick(product)
        }
    }

    override fun getItemCount() = list.size

    fun updateData(newList: List<Product>) {
        list = newList
        notifyDataSetChanged()
    }
}