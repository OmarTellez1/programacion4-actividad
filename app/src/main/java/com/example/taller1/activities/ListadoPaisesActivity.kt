package com.example.taller1.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taller1.R
import com.example.taller1.adapters.PaisAdapter
import com.example.taller1.modelos.Pais

class ListadoPaisesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val linkEcuador: String = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e8/Flag_of_Ecuador.svg/960px-Flag_of_Ecuador.svg.png"
        val linkColombia: String = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/21/Flag_of_Colombia.svg/960px-Flag_of_Colombia.svg.png"
        val linkPeru: String = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/15/Flag_of_Peru_%281825%E2%80%931884%29.svg/960px-Flag_of_Peru_%281825%E2%80%931884%29.svg.png"

        val listadoPaises = listOf<Pais>(
            Pais(linkEcuador, "Ecuador", "Quito", "1.000.000"),
            Pais(linkColombia, "Colombia", "Bogota", "1.900.000"),
            Pais(linkPeru, "Peru", "Lima", "10.000.000")
        )
        val adapter = PaisAdapter(listadoPaises){
            Toast.makeText(this,it.nombre + " seleccionado ", Toast.LENGTH_LONG).show()
        }
        setContentView(R.layout.activity_listado_paises)
        val vista = findViewById<RecyclerView>(R.id.main)
        vista.adapter = adapter
        vista.layoutManager = GridLayoutManager(this, 2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}