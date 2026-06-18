package com.example.taller1.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.taller1.R
import com.example.taller1.modelos.Pais

class PaisAdapter(private var datos: List<Pais>, var click: (Pais) -> Unit): RecyclerView.Adapter<PaisAdapter.PaisHolder>() {

    class PaisHolder(view: View): RecyclerView.ViewHolder(view){
        var vista : View
        var imagen : ImageView
        var txtNombre : TextView
        var txtCapital : TextView
        var txtPoblacion : TextView

        init {
            vista = view
            imagen = view.findViewById(R.id.imagen)
            txtNombre = view.findViewById(R.id.txtNombre)
            txtCapital = view.findViewById(R.id.txtCapital)
            txtPoblacion = view.findViewById(R.id.txtPoblacion)
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaisHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_pais, parent, false)
        return PaisHolder(vista)
    }

    override fun onBindViewHolder(holder: PaisHolder, position: Int) {
        val pais = datos[position]
        Glide.with(holder.itemView.context).load(pais.urlImagen).into(holder.imagen)
        holder.txtNombre.text = pais.nombre
        holder.txtCapital.text = pais.capital
        holder.txtPoblacion.text = pais.poblacion
        holder.vista.setOnClickListener{
            click(pais)
        }
    }
    override fun getItemCount() = datos.size



}