package com.example.taller1.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.taller1.R

class ConversorUnidadesActivity : AppCompatActivity() {
    lateinit var edtValor: EditText
    lateinit var  btnConvertir: Button
    lateinit var txtResultado: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_conversor_unidades)
        edtValor = findViewById<EditText>(R.id.edtValor)
        btnConvertir = findViewById<Button>(R.id.btnConvertir)
        txtResultado = findViewById<TextView>(R.id.txtResultado)
        btnConvertir.setOnClickListener {
            var kilos = edtValor.text.toString()
            if(kilos.isEmpty()){
                Toast.makeText(this, "Ingrese un valor", Toast.LENGTH_LONG).show()
            }else{
                var operacion: Double = kilos.toDouble() * 2.20462
                txtResultado.setText((Math.round(operacion).toString()))
            }

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}