package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentProfileBinding
import com.example.shale_nammapride.models.User
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserProfile()

        binding.btnLogout.setOnClickListener {
            auth.signOut()
            findNavController().navigate(R.id.action_splashFragment_to_loginFragment) // Adjust as per nav graph
            // Since Profile is in bottom nav, we might need a specific action or pop everything
            activity?.finish()
            // Typically you'd restart or navigate to login and clear stack
        }
    }

    private fun loadUserProfile() {
        val uid = auth.currentUser?.uid ?: return
        database.getReference(Constants.USERS).child(uid).get().addOnSuccessListener { snapshot ->
            val user = snapshot.getValue(User::class.java)
            user?.let {
                binding.tvProfileName.text = it.name
                binding.tvProfileRole.text = it.role
                
                if (it.role == "Admin") {
                    binding.tvDetail1Label.text = "School Name"
                    binding.tvDetail1Value.text = it.schoolName ?: "N/A"
                    binding.tvDetail2Label.text = "Headmaster"
                    binding.tvDetail2Value.text = it.headmasterName ?: it.name
                    binding.tvDetail3Label.text = "Contact"
                    binding.tvDetail3Value.text = it.contactInfo ?: it.email
                } else {
                    binding.tvDetail1Label.text = "Child Name"
                    binding.tvDetail1Value.text = it.childName ?: "N/A"
                    binding.tvDetail2Label.text = "Village"
                    binding.tvDetail2Value.text = it.village ?: "N/A"
                    binding.tvDetail3Label.text = "Email"
                    binding.tvDetail3Value.text = it.email
                }
            }
        }.addOnFailureListener {
            Toast.makeText(context, "Failed to load profile", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
