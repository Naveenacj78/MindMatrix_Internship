package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardMeal.setOnClickListener {
            findNavController().navigate(R.id.navigation_updates) // Update to specific Meal fragment later
        }

        binding.cardFacility.setOnClickListener {
            findNavController().navigate(R.id.navigation_gallery)
        }

        binding.cardStars.setOnClickListener {
            // Navigate to Student Stars
        }

        binding.cardAnnouncements.setOnClickListener {
            findNavController().navigate(R.id.navigation_updates)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
