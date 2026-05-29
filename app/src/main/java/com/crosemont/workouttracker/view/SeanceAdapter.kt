// Note : certaines fonctions ont été écrites avec l'aide de l'IA (Claude AI)

package com.crosemont.workouttracker.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.crosemont.workouttracker.R
import com.crosemont.workouttracker.model.Seance

class SeanceAdapter(
    private var seances: List<Seance>,
    private val onItemClick: (Seance) -> Unit
) : RecyclerView.Adapter<SeanceAdapter.SeanceViewHolder>() {

    inner class SeanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNom: TextView = itemView.findViewById(R.id.txtNomSeance)
        val txtDate: TextView = itemView.findViewById(R.id.txtDateSeance)
        val txtDuree: TextView = itemView.findViewById(R.id.txtDureeSeance)
        val txtBadgeDuree: TextView = itemView.findViewById(R.id.txtBadgeDuree)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeanceViewHolder {
        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_seance, parent, false)
        return SeanceViewHolder(vue)
    }

    override fun onBindViewHolder(holder: SeanceViewHolder, position: Int) {
        val seance = seances[position]
        holder.txtNom.text = seance.nom
        holder.txtDate.text = seance.date
        holder.txtDuree.text = holder.itemView.context
            .getString(R.string.format_duree, seance.duree_min)
        holder.txtBadgeDuree.text = "${seance.duree_min} min"
        holder.itemView.setOnClickListener { onItemClick(seance) }
    }

    override fun getItemCount(): Int = seances.size

    fun getSeanceAt(position: Int): Seance = seances[position]

    fun mettreAJour(nouvelles: List<Seance>) {
        seances = nouvelles
        notifyDataSetChanged()
    }
}