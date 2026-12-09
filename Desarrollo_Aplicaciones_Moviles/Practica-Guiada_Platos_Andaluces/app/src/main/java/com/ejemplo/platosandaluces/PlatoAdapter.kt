package com.ejemplo.platosandaluces

import android.view.LayoutInflater
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PlatoAdapter(
    private val platos: List<Plato>,
    private val alModificar: (Plato) -> Unit,
    private val alBorrar: (Plato) -> Unit
) : RecyclerView.Adapter<PlatoAdapter.PlatoViewHolder>() {

    class PlatoViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val nombre: TextView = vista.findViewById(R.id.tvNombre)
        val ciudad: TextView = vista.findViewById(R.id.tvCiudad)
        val tipo: TextView = vista.findViewById(R.id.tvTipo)
        val opciones: ImageButton = vista.findViewById(R.id.btOpciones)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlatoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_plato, parent, false)
        return PlatoViewHolder(vista)
    }

    override fun getItemCount(): Int = platos.size

    override fun onBindViewHolder(holder: PlatoViewHolder, position: Int) {
        val plato = platos[position]
        holder.nombre.text = plato.nombre
        holder.ciudad.text = plato.ciudad
        holder.tipo.text = plato.tipo
        holder.opciones.contentDescription = holder.itemView.context.getString(
            R.string.acciones_de, plato.nombre
        )

        // Cada vez que se reutiliza una ficha, su menú pasa a apuntar al plato que muestra.
        holder.itemView.setOnCreateContextMenuListener { menu, vista, _ ->
            MenuInflater(vista.context).inflate(R.menu.menu_plato, menu)
            menu.setHeaderTitle(plato.nombre)
            menu.findItem(R.id.accionModificar).setOnMenuItemClickListener {
                alModificar(plato)
                true
            }
            menu.findItem(R.id.accionBorrar).setOnMenuItemClickListener {
                alBorrar(plato)
                true
            }
        }

        holder.opciones.setOnClickListener { holder.itemView.showContextMenu() }
        holder.opciones.setOnLongClickListener { holder.itemView.showContextMenu() }
    }
}
