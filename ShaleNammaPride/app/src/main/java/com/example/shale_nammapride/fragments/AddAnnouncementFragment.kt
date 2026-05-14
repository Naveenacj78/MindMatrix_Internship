package com.example.shale_nammapride.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.databinding.FragmentAddAnnouncementBinding
import com.example.shale_nammapride.models.Announcement
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class AddAnnouncementFragment : Fragment() {

    private var _binding: FragmentAddAnnouncementBinding? = null
    private val binding get() = _binding!!
    private val database = FirebaseDatabase.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddAnnouncementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val types = arrayOf("Holiday", "Event", "Exam", "Notice", "Other")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, types)
        binding.autoAnnType.setAdapter(adapter)

        binding.btnSaveAnnouncement.setOnClickListener {
            saveAnnouncement()
        }
    }

    private fun saveAnnouncement() {
        val title = binding.etAnnTitle.text.toString().trim()
        val message = binding.etAnnMessage.text.toString().trim()
        val type = binding.autoAnnType.text.toString()

        if (title.isEmpty() || message.isEmpty() || type.isEmpty()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val id = database.getReference(Constants.ANNOUNCEMENTS).push().key ?: return
        val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        
        val announcement = Announcement(
            id = id,
            title = title,
            message = message,
            date = date,
            type = type,
            timestamp = System.currentTimeMillis()
        )

        database.getReference(Constants.ANNOUNCEMENTS).child(id).setValue(announcement)
            .addOnSuccessListener {
                Toast.makeText(context, "Announcement posted", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to post", Toast.LENGTH_SHORT).show()
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
