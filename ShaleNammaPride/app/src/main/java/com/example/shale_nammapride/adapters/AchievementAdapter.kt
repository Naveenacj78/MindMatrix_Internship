package com.example.shale_nammapride.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shale_nammapride.databinding.ItemAchievementBinding
import com.example.shale_nammapride.models.Achievement

class AchievementAdapter(private val achievements: List<Achievement>) :
    RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder>() {

    class AchievementViewHolder(val binding: ItemAchievementBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AchievementViewHolder {
        val binding = ItemAchievementBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AchievementViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AchievementViewHolder, position: Int) {
        val achievement = achievements[position]
        holder.binding.apply {
            tvStudentName.text = achievement.studentName
            tvAchievementTitle.text = achievement.title
            tvDescription.text = achievement.description
            
            ivStar.visibility = if (achievement.isStudentOfTheWeek) View.VISIBLE else View.GONE

            Glide.with(ivStudent.context)
                .load(achievement.studentPhotoUrl)
                .placeholder(android.R.drawable.ic_menu_report_image)
                .into(ivStudent)
        }
    }

    override fun getItemCount(): Int = achievements.size
}
