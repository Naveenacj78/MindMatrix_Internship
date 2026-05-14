package com.example.shale_nammapride.fragments

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.databinding.FragmentAddAchievementBinding
import com.example.shale_nammapride.models.Achievement
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage

class AddAchievementFragment : Fragment() {

    private var _binding: FragmentAddAchievementBinding? = null
    private val binding get() = _binding!!
    private var imageUri: Uri? = null
    private val database = FirebaseDatabase.getInstance()
    private val storage = FirebaseStorage.getInstance()

    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            imageUri = result.data?.data
            binding.ivStudentPhoto.setImageURI(imageUri)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddAchievementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardStudentPhoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            imagePickerLauncher.launch(intent)
        }

        binding.btnSaveAchievement.setOnClickListener {
            saveAchievement()
        }
    }

    private fun saveAchievement() {
        val name = binding.etStudentName.text.toString().trim()
        val title = binding.etAchievementTitle.text.toString().trim()
        val desc = binding.etAchievementDesc.text.toString().trim()
        val isStudentOfTheWeek = binding.switchStudentOfWeek.isChecked

        if (name.isEmpty() || title.isEmpty() || desc.isEmpty() || imageUri == null) {
            Toast.makeText(context, "Please fill all fields and select a photo", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE
        binding.btnSaveAchievement.isEnabled = false

        val achievementId = database.getReference(Constants.ACHIEVEMENTS).push().key ?: return
        val storageRef = storage.getReference("achievement_images").child("$achievementId.jpg")

        storageRef.putFile(imageUri!!).addOnSuccessListener {
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                val achievement = Achievement(
                    id = achievementId,
                    studentName = name,
                    studentPhotoUrl = uri.toString(),
                    title = title,
                    description = desc,
                    isStudentOfTheWeek = isStudentOfTheWeek,
                    timestamp = System.currentTimeMillis()
                )

                database.getReference(Constants.ACHIEVEMENTS).child(achievementId).setValue(achievement)
                    .addOnSuccessListener {
                        binding.progressBar.visibility = View.GONE
                        Toast.makeText(context, "Achievement added successfully", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    }
            }
        }.addOnFailureListener {
            binding.progressBar.visibility = View.GONE
            binding.btnSaveAchievement.isEnabled = true
            Toast.makeText(context, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
