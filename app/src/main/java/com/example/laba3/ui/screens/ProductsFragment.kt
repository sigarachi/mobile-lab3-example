package com.example.laba3.ui.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba3.data.models.ProductDataSpec
import com.example.laba3.data.repository.CartRepository
import com.example.laba3.data.repository.ProductRepository
import com.example.laba3.databinding.FragmentProductsBinding
import com.example.laba3.ui.adapters.ProductsAdapter

class ProductsFragment: Fragment() {

    private var _binding: FragmentProductsBinding? = null

    private val binding get() = _binding!!

    private lateinit var productsAdapter: ProductsAdapter

    private var onCartUpdate: (() -> Unit)? = null

    fun setOnCartUpdateListener(listener: () -> Unit) {
        this.onCartUpdate = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductsBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
        loadData()
    }

    private fun loadData() {
        productsAdapter.submitList(ProductRepository().getProducts())
    }
    private fun setupUI() {
        productsAdapter = ProductsAdapter { product ->  addToCart(product)}

        val recycler = binding.recycler

        recycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = productsAdapter
            addItemDecoration(androidx.recyclerview.widget.DividerItemDecoration(
                requireContext(),
                LinearLayoutManager.VERTICAL
            ))
        }

    }

    private fun addToCart(product: ProductDataSpec) {
        CartRepository.addToCart(product)
        onCartUpdate?.invoke()

        android.widget.Toast.makeText(
            requireContext(),
            "${product.name} добавлен в корзину",
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}