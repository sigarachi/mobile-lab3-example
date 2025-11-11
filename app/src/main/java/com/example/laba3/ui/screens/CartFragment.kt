import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba3.ReceiptActivity
import com.example.laba3.data.repository.CartRepository
import com.example.laba3.databinding.FragmentCartBinding
import com.example.laba3.ui.adapters.CartAdapter

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private lateinit var cartAdapter: CartAdapter

    private var onCartUpdate: (() -> Unit)? = null

    fun setOnCartUpdateListener(listener: () -> Unit) {
        this.onCartUpdate = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        loadCartData()
    }

    private fun setupUI() {
        cartAdapter = CartAdapter(
            onQuantityChange = { product, quantity ->
                if (quantity > 0) {
                    CartRepository.updateQuantity(product, quantity)
                } else {
                    CartRepository.removeFromCart(product)
                }
                loadCartData()
                onCartUpdate?.invoke()
            },
            onRemoveItem = { product ->
                CartRepository.removeFromCart(product)
                loadCartData()
                onCartUpdate?.invoke()
            }
        )

        binding.cartRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }

        binding.checkoutButton.setOnClickListener {
            if (CartRepository.cartItems.isNotEmpty()) {
                showOrderConfirmation()
                onCartUpdate?.invoke()
            } else {
                Toast.makeText(requireContext(), "Корзина пуста", Toast.LENGTH_SHORT).show()
            }
        }

        binding.clearCartButton.setOnClickListener {
            CartRepository.clearCart()
            loadCartData()
            onCartUpdate?.invoke()
        }
    }

    private fun loadCartData() {
        cartAdapter.submitList(CartRepository.cartItems.toList())
        print(CartRepository.cartItems.toList())
        updateTotalPrice()

        val isEmpty = CartRepository.cartItems.isEmpty()
        binding.emptyCartMessage.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.cartRecyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
        binding.totalPriceContainer.visibility = if (isEmpty) View.GONE else View.VISIBLE
        binding.buttonsContainer.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    private fun updateTotalPrice() {
        binding.totalPrice.text = "${String.format("%.2f", CartRepository.getTotalPrice())}"
    }

    private fun showOrderConfirmation() {
        if (CartRepository.cartItems.isNotEmpty()) {

            val orderTotal = CartRepository.getTotalPrice()
            val orderItems = CartRepository.cartItems.toList()

            OrderManager.saveOrder(orderItems, orderTotal)

            CartRepository.clearCart()
            loadCartData()

            startActivity(Intent(requireContext(), ReceiptActivity::class.java))
        } else {
            Toast.makeText(requireContext(), "Корзина пуста", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}