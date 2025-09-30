package com.example.balasai_assessment.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.balasai_assessment.R
import com.example.balasai_assessment.model.Country

class CountryAdapter (val items:List<Country>): RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    class CountryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameRegionText: TextView = itemView.findViewById(R.id.nameRegionText)
        private val codeText: TextView = itemView.findViewById(R.id.codeText)
        private val capitalText: TextView = itemView.findViewById(R.id.capitalText)

        fun bind(country: Country) {
            nameRegionText.text = "${country.name}, ${country.region}"
            codeText.text = country.code
            capitalText.text = country.capital
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        holder.bind(items[position])
    }
}