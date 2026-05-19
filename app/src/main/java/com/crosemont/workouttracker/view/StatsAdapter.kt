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
        val txtStat: TextView = itemView.findViewById(R.id.txtStat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatsViewHolder {
        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stat, parent, false)
        return StatsViewHolder(vue)
    }

    override fun onBindViewHolder(holder: StatsViewHolder, position: Int) {
        val stat = stats[position]
        holder.txtStat.text = buildString {
            append(stat.nomExercice)
            append("\nMeilleur poids : ${String.format("%.1f", stat.meilleurPoids)} kg")
            append("  |  1RM : ${String.format("%.1f", stat.unRM)} kg")
            if (stat.caloriesBrulees > 0) {
                append("\nCalories : ${String.format("%.1f", stat.caloriesBrulees)} kcal")
            }
        }
    }

    override fun getItemCount(): Int = stats.size

    fun mettreAJour(nouvelles: List<StatistiqueExercice>) {
        stats = nouvelles
        notifyDataSetChanged()
    }
}