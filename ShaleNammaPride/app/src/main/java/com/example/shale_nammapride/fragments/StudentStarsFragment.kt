package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shale_nammapride.adapters.AchievementAdapter
import com.example.shale_nammapride.databinding.FragmentStudentStarsBinding
import com.example.shale_nammapride.models.Achievement
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class StudentStarsFragment : Fragment() {

    private var _binding: FragmentStudentStarsBinding? = null
    private val binding get() = _binding!!
    private val database = FirebaseDatabase.getInstance()
    private val achievementsList = mutableListOf<Achievement>()
    private lateinit var adapter: AchievementAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentStarsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        fetchAchievements()
        checkUserRole()
    }

    private fun setupRecyclerView() {
        adapter = AchievementAdapter(achievementsList)
        binding.rvAchievements.layoutManager = LinearLayoutManager(context)
        binding.rvAchievements.adapter = adapter
    }

    private fun fetchAchievements() {
        database.getReference(Constants.ACHIEVEMENTS)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    achievementsList.clear()
                    for (data in snapshot.children) {
                        val achievement = data.getValue(Achievement::class.java)
                        achievement?.let { achievementsList.add(it) }
                    }
                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }

    private fun checkUserRole() {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        database.getReference(Constants.USERS).child(uid).child("role")
            .get().addOnSuccessListener { snapshot ->
                if (snapshot.value == "Admin") {
                    binding.fabAddAchievement.visibility = View.VISIBLE
                }
            }
            
        binding.fabAddAchievement.setOnClickListener {
            // Logic to show add achievement dialog or navigate to add screen
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
