package com.example.taller1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.taller1.activities.ContadorClicksActivity
import com.example.taller1.activities.ConversorUnidadesActivity
import com.example.taller1.activities.ListadoPaisesActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.btnContadorClicks).setOnClickListener {
            startActivity(Intent(this, ContadorClicksActivity::class.java))
        }
        findViewById<Button>(R.id.btnConversorUnidades).setOnClickListener {
            startActivity(Intent(this, ConversorUnidadesActivity::class.java))
        }
        findViewById<Button>(R.id.btnListadoPaises).setOnClickListener {
            startActivity(Intent(this, ListadoPaisesActivity::class.java))
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}