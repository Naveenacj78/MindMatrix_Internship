package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shale_nammapride.adapters.AnnouncementAdapter
import com.example.shale_nammapride.databinding.FragmentUpdatesBinding
import com.example.shale_nammapride.models.Announcement
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class UpdatesFragment : Fragment() {

    private var _binding: FragmentUpdatesBinding? = null
    private val binding get() = _binding!!
    private val database = FirebaseDatabase.getInstance()
    private val announcementList = mutableListOf<Announcement>()
    private lateinit var adapter: AnnouncementAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpdatesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        fetchAnnouncements()
        checkUserRole()
    }

    private fun setupRecyclerView() {
        adapter = AnnouncementAdapter(announcementList)
        binding.rvAnnouncements.layoutManager = LinearLayoutManager(context)
        binding.rvAnnouncements.adapter = adapter
    }

    private fun fetchAnnouncements() {
        database.getReference(Constants.ANNOUNCEMENTS)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    announcementList.clear()
                    for (data in snapshot.children) {
                        val announcement = data.getValue(Announcement::class.java)
                        announcement?.let { announcementList.add(it) }
                    }
                    announcementList.sortByDescending { it.timestamp }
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
                    binding.fabAddAnnouncement.visibility = View.VISIBLE
                }
            }

        binding.fabAddAnnouncement.setOnClickListener {
            // Logic to show add announcement dialog
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
