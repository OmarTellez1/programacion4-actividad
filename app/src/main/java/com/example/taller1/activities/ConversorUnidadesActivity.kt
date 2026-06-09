package com.example.taller1.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}