// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.crosemont.workouttracker.R
import com.crosemont.workouttracker.model.StatistiqueExercice

class StatsAdapter(
    private var stats: List<StatistiqueExercice>
) : RecyclerView.Adapter<StatsAdapter.StatsViewHolder>() {

    inner class StatsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNomStat: TextView = itemView.findViewById(R.id.txtNomStat)
        val txtMeilleurPoidsVal: TextView = itemView.findViewById(R.id.txtMeilleurPoidsVal)
        val txt1RMVal: TextView = itemView.findViewById(R.id.txt1RMVal)
        val txtCalVal: TextView = itemView.findViewById(R.id.txtCalVal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatsViewHolder {
        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stat, parent, false)
        return StatsViewHolder(vue)
    }

    override fun onBindViewHolder(holder: StatsViewHolder, position: Int) {
        val stat = stats[position]
        holder.txtNomStat.text = stat.nomExercice
        holder.txtMeilleurPoidsVal.text = "${String.format("%.1f", stat.meilleurPoids)} kg"
        holder.txt1RMVal.text = "${String.format("%.1f", stat.unRM)} kg"
        holder.txtCalVal.text = if (stat.caloriesBrulees > 0)
            "${String.format("%.1f", stat.caloriesBrulees)} kcal"
        else "—"
    }

    override fun getItemCount(): Int = stats.size

    fun mettreAJour(nouvelles: List<StatistiqueExercice>) {
        stats = nouvelles
        notifyDataSetChanged()
    }
}