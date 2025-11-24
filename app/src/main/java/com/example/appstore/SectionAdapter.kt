package com.example.appstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SectionAdapter(
    private val sections: List<Section>
) : RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    // dùng chung pool để tối ưu nested RecyclerView
    private val viewPool = RecyclerView.RecycledViewPool()

    class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvSectionTitle)
        val rvApps: RecyclerView = itemView.findViewById(R.id.rvApps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sections[position]
        holder.tvTitle.text = section.title

        val layoutManager = LinearLayoutManager(
            holder.rvApps.context,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        holder.rvApps.layoutManager = layoutManager
        holder.rvApps.adapter = AppAdapter(section.apps)
        holder.rvApps.setRecycledViewPool(viewPool)
    }

    override fun getItemCount(): Int = sections.size
}