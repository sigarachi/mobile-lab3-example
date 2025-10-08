package com.example.laba3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.mutableStateOf
import androidx.fragment.app.Fragment
import com.example.laba3.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {


    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUI()
    }

    private fun setupUI() {

        binding.actionButton.setOnClickListener {

            binding.titleTextView.text = "Button clicked!"


            binding.progressBar.visibility = View.VISIBLE

            binding.root.postDelayed({
                binding.progressBar.visibility = View.GONE
                binding.titleTextView.text = "Home Screen"
            }, 2000)
        }


        binding.titleTextView.setOnLongClickListener {
            binding.titleTextView.text = "Long press detected!"
            true
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}