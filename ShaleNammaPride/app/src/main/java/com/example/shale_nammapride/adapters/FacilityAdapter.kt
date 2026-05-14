package com.example.shale_nammapride.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shale_nammapride.databinding.ItemFacilityBinding
import com.example.shale_nammapride.models.Facility

class FacilityAdapter(private val facilities: List<Facility>) :
    RecyclerView.Adapter<FacilityAdapter.FacilityViewHolder>() {

    class FacilityViewHolder(val binding: ItemFacilityBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacilityViewHolder {
        val binding = ItemFacilityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FacilityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FacilityViewHolder, position: Int) {
        val facility = facilities[position]
        holder.binding.apply {
            tvFacilityName.text = facility.name
            tvFacilityDesc.text = facility.description
            
            Glide.with(ivFacility.context)
                .load(facility.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivFacility)
        }
    }

    override fun getItemCount(): Int = facilities.size
}
