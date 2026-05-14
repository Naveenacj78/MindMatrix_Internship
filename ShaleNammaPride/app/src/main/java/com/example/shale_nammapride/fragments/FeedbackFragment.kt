package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.shale_nammapride.databinding.FragmentFeedbackBinding
import com.example.shale_nammapride.models.Feedback
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class FeedbackFragment : Fragment() {

    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private val database = FirebaseDatabase.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = arrayOf("School Infrastructure", "Meals", "Teaching", "Sports", "Cleanliness", "Other")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        binding.autoCategory.setAdapter(adapter)

        binding.btnSubmitFeedback.setOnClickListener {
            submitFeedback()
        }
    }

    private fun submitFeedback() {
        val message = binding.etFeedback.text.toString().trim()
        val category = binding.autoCategory.text.toString()
        val isAnonymous = binding.switchAnonymous.isChecked

        if (message.isEmpty() || category.isEmpty()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val feedbackId = database.getReference(Constants.FEEDBACK).push().key ?: ""
        val username = if (isAnonymous) null else auth.currentUser?.email ?: "User"

        val feedback = Feedback(
            feedbackId = feedbackId,
            message = message,
            category = category,
            anonymous = isAnonymous,
            username = username,
            timestamp = System.currentTimeMillis()
        )

        database.getReference(Constants.FEEDBACK).child(feedbackId).setValue(feedback)
            .addOnSuccessListener {
                Toast.makeText(context, "Feedback submitted successfully", Toast.LENGTH_SHORT).show()
                binding.etFeedback.text?.clear()
                binding.autoCategory.text?.clear()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to submit feedback", Toast.LENGTH_SHORT).show()
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
