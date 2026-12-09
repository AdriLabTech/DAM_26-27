package com.ejemplo.platosandaluces

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    private val platos = platosDeEjemplo().toMutableList()
    private lateinit var lista: RecyclerView
    private lateinit var avisoVacio: TextView
    private lateinit var adaptador: PlatoAdapter

    private val abrirEditor = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        if (resultado.resultCode == Activity.RESULT_OK) {
            val datos = resultado.data?.getBundleExtra(Plato.EXTRA_PLATO)
            Plato.desdeBundle(datos)?.let { aplicarResultado(it) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setSupportActionBar(findViewById(R.id.toolbarLista))

        lista = findViewById(R.id.rvPlatos)
        avisoVacio = findViewById(R.id.tvVacio)
        adaptador = PlatoAdapter(
            platos,
            alModificar = { abrirFormulario(it) },
            alBorrar = { confirmarBorrado(it) }
        )
        lista.layoutManager = LinearLayoutManager(this)
        lista.adapter = adaptador

        actualizarAvisoVacio()
        configurarMenuBarra()
    }

    private fun configurarMenuBarra() {
        addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_principal, menu)
            }

            override fun onMenuItemSelected(item: MenuItem): Boolean {
                return when (item.itemId) {
                    R.id.accionNuevo -> {
                        abrirFormulario()
                        true
                    }
                    R.id.accionAcerca -> {
                        mostrarAcercaDe()
                        true
                    }
                    else -> false
                }
            }
        }, this)
    }

    private fun abrirFormulario(plato: Plato? = null) {
        val peticion = Intent(this, EditorPlatoActivity::class.java)
        if (plato != null) {
            peticion.putExtra(Plato.EXTRA_PLATO, plato.aBundle())
        }
        abrirEditor.launch(peticion)
    }

    private fun aplicarResultado(plato: Plato) {
        if (plato.id == Plato.ID_NUEVO) {
            val nuevoId = (platos.maxOfOrNull { it.id } ?: 0) + 1
            val posicionNueva = platos.size
            platos.add(plato.copy(id = nuevoId))
            adaptador.notifyItemInserted(posicionNueva)
            actualizarAvisoVacio()
            lista.scrollToPosition(posicionNueva)
            Toast.makeText(this, R.string.plato_anadido, Toast.LENGTH_SHORT).show()
            return
        }

        val posicion = platos.indexOfFirst { it.id == plato.id }
        if (posicion == -1) return

        platos[posicion] = plato
        adaptador.notifyItemChanged(posicion)
        Toast.makeText(this, R.string.plato_modificado, Toast.LENGTH_SHORT).show()
    }

    private fun confirmarBorrado(plato: Plato) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.titulo_borrar)
            .setMessage(getString(R.string.confirmar_borrado, plato.nombre))
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.borrar) { _, _ -> borrarPlato(plato.id) }
            .show()
    }

    private fun borrarPlato(id: Int) {
        val posicion = platos.indexOfFirst { it.id == id }
        if (posicion == -1) return

        platos.removeAt(posicion)
        adaptador.notifyItemRemoved(posicion)
        actualizarAvisoVacio()
        Toast.makeText(this, R.string.plato_borrado, Toast.LENGTH_SHORT).show()
    }

    private fun mostrarAcercaDe() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.acerca_de)
            .setMessage(R.string.texto_acerca_de)
            .setPositiveButton(R.string.aceptar, null)
            .show()
    }

    private fun actualizarAvisoVacio() {
        avisoVacio.visibility = if (platos.isEmpty()) View.VISIBLE else View.GONE
    }
}
