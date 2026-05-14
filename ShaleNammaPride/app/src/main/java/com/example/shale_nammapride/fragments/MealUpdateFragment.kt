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
import com.example.shale_nammapride.databinding.FragmentMealUpdateBinding
import com.example.shale_nammapride.models.MealUpdate
import com.example.shale_nammapride.utils.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import java.text.SimpleDateFormat
import java.util.*

class MealUpdateFragment : Fragment() {

    private var _binding: FragmentMealUpdateBinding? = null
    private val binding get() = _binding!!
    private var imageUri: Uri? = null
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    private val storage = FirebaseStorage.getInstance()

    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            imageUri = result.data?.data
            binding.ivMeal.setImageURI(imageUri)
            binding.tvUploadHint.visibility = View.GONE
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMealUpdateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        binding.tvDate.text = "Today's Date: $currentDate"

        checkIfAlreadyUpdated(currentDate)

        binding.cardImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            imagePickerLauncher.launch(intent)
        }

        binding.btnSubmit_meal.setOnClickListener {
            uploadMealUpdate(currentDate)
        }
    }

    private fun checkIfAlreadyUpdated(date: String) {
        database.getReference(Constants.MEAL_UPDATES).child(date.replace(" ", "_"))
            .get().addOnSuccessListener { snapshot ->
                if (snapshot.exists()) {
                    binding.btnSubmit_meal.isEnabled = false
                    binding.btnSubmit_meal.text = "Already Updated Today"
                    Toast.makeText(context, "Today's meal update already exists!", Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun uploadMealUpdate(date: String) {
        val menu = binding.etMenu.text.toString().trim()
        if (imageUri == null || menu.isEmpty()) {
            Toast.makeText(context, "Please select an image and enter the menu", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE
        binding.btnSubmit_meal.isEnabled = false

        val fileName = "meal_${date.replace(" ", "_")}.jpg"
        val storageRef = storage.getReference("meal_images").child(fileName)

        storageRef.putFile(imageUri!!).addOnSuccessListener {
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                val mealUpdate = MealUpdate(
                    id = date.replace(" ", "_"),
                    date = date,
                    imageUrl = uri.toString(),
                    menu = menu,
                    uploadedBy = auth.currentUser?.displayName ?: "Admin",
                    timestamp = System.currentTimeMillis()
                )

                database.getReference(Constants.MEAL_UPDATES)
                    .child(mealUpdate.id)
                    .setValue(mealUpdate)
                    .addOnSuccessListener {
                        binding.progressBar.visibility = View.GONE
                        Toast.makeText(context, "Meal updated successfully!", Toast.LENGTH_SHORT).show()
                        parentFragmentManager.popBackStack()
                    }
            }
        }.addOnFailureListener {
            binding.progressBar.visibility = View.GONE
            binding.btnSubmit_meal.isEnabled = true
            Toast.makeText(context, "Upload failed: ${it.message}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
