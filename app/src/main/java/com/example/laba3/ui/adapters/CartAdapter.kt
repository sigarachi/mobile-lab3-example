package com.example.laba3.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.laba3.R
import com.example.laba3.data.models.CartItemSpec
import com.example.laba3.data.models.ProductDataSpec
import com.example.laba3.data.repository.CartRepository
import com.example.laba3.databinding.ItemCartBinding

class CartAdapter( private val onQuantityChange: (ProductDataSpec, Int) -> Unit,
                   private val onRemoveItem: (ProductDataSpec) -> Unit): ListAdapter<CartItemSpec, CartAdapter.CartViewHolder>(CartDiffSpec()) {
    inner class CartViewHolder( private val binding: ItemCartBinding): RecyclerView.ViewHolder(binding.root) {
        private val prName: TextView = itemView.findViewById(R.id.prName)
        private val prDescription: TextView = itemView.findViewById(R.id.prDescription)
        private val price: TextView = itemView.findViewById(R.id.price)
        private val count: TextView = itemView.findViewById(R.id.count)

        fun bind(item: CartItemSpec) {
            prName.text = item.product.name
            prDescription.text = item.product.description
            price.text = item.product.price.toString()

            // Обработчик клика на элементе
            binding.increaseButton.setOnClickListener {
                onQuantityChange(item.product, item.quantity + 1)
            }

            binding.decreaseButton.setOnClickListener {
                onQuantityChange(item.product, item.quantity - 1)
            }

//            binding.removeButton.setOnClickListener {
//                onRemoveItem(item.product)
//            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(view)
    }

    // Привязка данных к ViewHolder
    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }
}

class CartDiffSpec : DiffUtil.ItemCallback<CartItemSpec>() {

    override fun areItemsTheSame(
        oldItem: CartItemSpec,
        newItem: CartItemSpec
    ): Boolean {
        return oldItem.product.id == newItem.product.id
    }

    override fun areContentsTheSame(
        oldItem: CartItemSpec,
        newItem: CartItemSpec
    ): Boolean {
        return oldItem == newItem
    }
}