package com.karnataka.quizapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.karnataka.quizapp.R
import com.karnataka.quizapp.data.District

class DistrictAdapter(
    private val districts: List<District>,
    private val onDistrictClick: (District) -> Unit
) : RecyclerView.Adapter<DistrictAdapter.DistrictViewHolder>() {

    class DistrictViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDistrictName: TextView = itemView.findViewById(R.id.tvDistrictName)
        val tvDistrictNameKannada: TextView = itemView.findViewById(R.id.tvDistrictNameKannada)
        val cardView: CardView = itemView.findViewById(R.id.cardDistrict)
        val tvNumber: TextView = itemView.findViewById(R.id.tvNumber)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DistrictViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_district, parent, false)
        return DistrictViewHolder(view)
    }

    override fun onBindViewHolder(holder: DistrictViewHolder, position: Int) {
        val district = districts[position]
        holder.tvDistrictName.text = district.name
        holder.tvDistrictNameKannada.text = district.nameKannada
        holder.tvNumber.text = "${position + 1}"
        holder.cardView.setOnClickListener { onDistrictClick(district) }
    }

    override fun getItemCount() = districts.size
}