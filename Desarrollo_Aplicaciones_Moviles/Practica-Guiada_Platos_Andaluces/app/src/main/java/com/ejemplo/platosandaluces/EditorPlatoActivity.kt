package com.ejemplo.platosandaluces

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditorPlatoActivity : AppCompatActivity() {
    private lateinit var campoNombre: EditText
    private lateinit var campoCiudad: EditText
    private lateinit var campoTipo: Spinner
    private var idPlato = Plato.ID_NUEVO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editor_plato)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        campoNombre = findViewById(R.id.etNombre)
        campoCiudad = findViewById(R.id.etCiudad)
        campoTipo = findViewById(R.id.spTipo)


        val adaptadorTipos = ArrayAdapter.createFromResource(
            this, R.array.tipos_plato, android.R.layout.simple_spinner_item
        )
        adaptadorTipos.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        campoTipo.adapter = adaptadorTipos


        val plato = Plato.desdeBundle(intent.getBundleExtra(Plato.EXTRA_PLATO))
        idPlato = plato?.id ?: Plato.ID_NUEVO
        val barra = findViewById<Toolbar>(R.id.toolbarEditor)
        barra.setTitle(if (plato == null) R.string.nuevo_plato else R.string.modificar_plato)
        if (savedInstanceState == null && plato != null) {
            campoNombre.setText(plato.nombre)
            campoCiudad.setText(plato.ciudad)
            val posicion = adaptadorTipos.getPosition(plato.tipo)
            if (posicion >= 0) campoTipo.setSelection(posicion)
        }
        findViewById<Button>(R.id.btGuardar).setOnClickListener { guardar() }
        findViewById<Button>(R.id.btCancelar).setOnClickListener { finish() }

    }

    private fun guardar() {
        val nombre = campoNombre.text.toString().trim()
        val ciudad = campoCiudad.text.toString().trim()
        if (nombre.isBlank()) {
            campoNombre.error = getString(R.string.error_nombre)
            campoNombre.requestFocus()
            return
        }
        if (ciudad.isBlank()) {
            campoCiudad.error = getString(R.string.error_ciudad)
            campoCiudad.requestFocus()
            return
        }
        val tipo = campoTipo.selectedItem.toString()
        val plato = Plato(idPlato, nombre, ciudad, tipo)
        val respuesta = Intent().putExtra(Plato.EXTRA_PLATO, plato.aBundle())
        setResult(Activity.RESULT_OK, respuesta)
        finish()
    }
}