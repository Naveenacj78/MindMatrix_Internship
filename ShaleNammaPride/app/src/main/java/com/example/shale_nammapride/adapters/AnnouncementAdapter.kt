package com.example.shale_nammapride.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.shale_nammapride.databinding.ItemAnnouncementBinding
import com.example.shale_nammapride.models.Announcement

class AnnouncementAdapter(private val announcements: List<Announcement>) :
    RecyclerView.Adapter<AnnouncementAdapter.AnnouncementViewHolder>() {

    class AnnouncementViewHolder(val binding: ItemAnnouncementBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnnouncementViewHolder {
        val binding = ItemAnnouncementBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AnnouncementViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnnouncementViewHolder, position: Int) {
        val announcement = announcements[position]
        holder.binding.apply {
            tvAnnouncementTitle.text = announcement.title
            tvAnnouncementMessage.text = announcement.message
            tvAnnouncementDate.text = announcement.date
            
            // Icon logic based on type could be added here
        }
    }

    override fun getItemCount(): Int = announcements.size
}
