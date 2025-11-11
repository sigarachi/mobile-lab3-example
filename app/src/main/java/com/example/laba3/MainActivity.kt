package com.example.laba3

import CartFragment
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.laba3.data.repository.CartRepository
import com.example.laba3.databinding.ActivityMainBinding
import com.example.laba3.ui.screens.ProductsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Показываем первый фрагмент при запуске
        if (savedInstanceState == null) {
            showProductsFragment()
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.productsFragment -> showProductsFragment()
                R.id.cartFragment -> showCartFragment()
            }
            true
        }
    }

    private fun updateCartBadge() {
        val cartCount = CartRepository.getCartItemsCount()

        println("CartCount: $cartCount")

        val badge = binding.bottomNav.getOrCreateBadge(R.id.cartFragment)
        if (cartCount > 0) {
            badge.number = cartCount
            badge.isVisible = true
        } else {
            badge.isVisible = false
        }
    }

    private fun showProductsFragment() {
        val fragment = ProductsFragment().apply {
            setOnCartUpdateListener {
                updateCartBadge()
            }
        }
        showFragment(fragment)
    }

    private fun showCartFragment() {
        val fragment = CartFragment().apply { setOnCartUpdateListener { updateCartBadge() } }
        showFragment(fragment)
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .addToBackStack(null) // опционально, для кнопки "назад"
            .commit()
    }
    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

}