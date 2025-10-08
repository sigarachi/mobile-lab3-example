package com.example.laba3.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.laba3.R
import com.example.laba3.data.models.ProductDataSpec

class ProductsAdapter(private val onItemClick: (ProductDataSpec) -> Unit = {}): ListAdapter<ProductDataSpec, ProductsAdapter.ProductViewHolder>(ProductDiffCallback()) {
    inner class ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        private val prName: TextView = itemView.findViewById(R.id.prName)
        private val prDescription: TextView = itemView.findViewById(R.id.prDescription)
        private val price: TextView = itemView.findViewById(R.id.price)

        fun bind(product: ProductDataSpec) {
            prName.text = product.name
            prDescription.text = product.description
            price.text = product.price.toString()

            // Обработчик клика на элементе
            itemView.setOnClickListener {
                onItemClick(product)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    // Привязка данных к ViewHolder
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val user = getItem(position)
        holder.bind(user)
    }
}

class ProductDiffCallback : DiffUtil.ItemCallback<ProductDataSpec>() {

    override fun areItemsTheSame(
        oldItem: ProductDataSpec,
        newItem: ProductDataSpec
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: ProductDataSpec,
        newItem: ProductDataSpec
    ): Boolean {
        return oldItem == newItem
    }
}