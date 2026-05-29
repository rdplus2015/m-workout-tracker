// Certaines parties de ce fichier ont été développées avec l'aide de l'IA (Claude, Anthropic)

package com.crosemont.workouttracker.view
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.crosemont.workouttracker.contract.SeanceContract
import com.crosemont.workouttracker.databinding.ActivitySeanceBinding
import com.crosemont.workouttracker.model.Seance
import com.crosemont.workouttracker.model.database.WorkoutRepository
import android.widget.Toast
import com.crosemont.workouttracker.R

import android.view.Menu
import android.view.MenuItem
import com.crosemont.workouttracker.presenter.SeancePresenter

class SeanceActivity : AppCompatActivity(), SeanceContract.View {
    private lateinit var binding: ActivitySeanceBinding
    private lateinit var presenter: SeanceContract.Presenter
    private lateinit var adapter: SeanceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivitySeanceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        val repository = WorkoutRepository(this)
        presenter = SeancePresenter(this, repository)

        adapter = SeanceAdapter(emptyList()) { seance ->
            naviguerVersDetail(seance.id)
        }
        binding.recyclerSeances.layoutManager = LinearLayoutManager(this)
        binding.recyclerSeances.adapter = adapter

        val swipeCallback = object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(rv: RecyclerView, vh: RecyclerView.ViewHolder,
                                t: RecyclerView.ViewHolder) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val seanceId = adapter.getSeanceAt(position).id

                AlertDialog.Builder(this@SeanceActivity)
                    .setTitle(R.string.titre_supprimer_seance)
                    .setMessage(R.string.msg_supprimer_seance)
                    .setPositiveButton(R.string.btn_supprimer) { _, _ ->
                        presenter.supprimerSeance(seanceId)
                    }
                    .setNegativeButton(R.string.btn_annuler) { _, _ ->
                        adapter.notifyItemChanged(position)
                    }
                    .show()
            }
        }
        ItemTouchHelper(swipeCallback).attachToRecyclerView(binding.recyclerSeances)

        binding.fabAjouter.setOnClickListener {
            naviguerVersDetail(-1L)
        }

        binding.editRecherche.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presenter.rechercherSeance(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onResume() {
        super.onResume()
        presenter.chargerSeances()
    }

    override fun afficherSeances(liste: List<Seance>) {
        adapter.mettreAJour(liste)
    }

    override fun afficherErreur(message: SeanceContract.MessageErreur) {
        val texte = when (message) {
            SeanceContract.MessageErreur.ErreurChargement -> getString(R.string.erreur_chargement)
            SeanceContract.MessageErreur.ErreurSuppression -> getString(R.string.erreur_suppression)
            SeanceContract.MessageErreur.AucunResultat -> getString(R.string.aucun_resultat)
        }
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show()
    }

    override fun naviguerVersDetail(seanceId: Long) {
        val intent = Intent(this, DetailSeanceActivity::class.java)
        intent.putExtra(getString(R.string.extra_seance_id), seanceId)
        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_seance, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_profil -> {
                startActivity(Intent(this, ProfilActivity::class.java))
                true
            }
            R.id.menu_stats -> {
                startActivity(Intent(this, StatsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}