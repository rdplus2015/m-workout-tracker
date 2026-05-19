// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)
package com.crosemont.workouttracker.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.crosemont.workouttracker.R
import com.crosemont.workouttracker.model.DetailSeance

// Adaptateur pour afficher les exercices d'une séance
class ExerciceAdapter(
    private var exercices: List<DetailSeance>,
    private val onSupprimerClick: (DetailSeance) -> Unit
) : RecyclerView.Adapter<ExerciceAdapter.ExerciceViewHolder>() {

    inner class ExerciceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNom: TextView = itemView.findViewById(R.id.txtNomExercice)
        val txtDetails: TextView = itemView.findViewById(R.id.txtDetailsExercice)
        val btnSupprimer: com.google.android.material.button.MaterialButton =
            itemView.findViewById(R.id.btnSupprimerExercice)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciceViewHolder {
        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exercice, parent, false)
        return ExerciceViewHolder(vue)
    }

    override fun onBindViewHolder(holder: ExerciceViewHolder, position: Int) {
        val exercice = exercices[position]
        holder.txtNom.text = exercice.nom

        // Affiche "3 séries x 10 reps - 80.0 kg" ou "3 séries x 10 reps - poids du corps"
        val poidsText = if (exercice.poids_kg != null) "${exercice.poids_kg} kg" else "poids du corps"
        holder.txtDetails.text = "${exercice.series} séries × ${exercice.repetitions} reps — $poidsText"

        holder.btnSupprimer.setOnClickListener { onSupprimerClick(exercice) }
    }

    override fun getItemCount(): Int = exercices.size

    fun mettreAJour(nouveaux: List<DetailSeance>) {
        exercices = nouveaux
        notifyDataSetChanged()
    }
}