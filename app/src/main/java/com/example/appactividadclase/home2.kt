package com.example.appactividadclase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class home2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home2)

        regresar()
        }
    fun regresar(){
        val btnReturn=findViewById<Button>(R.id.button2)
        btnReturn.setOnClickListener {
            val regresarH = Intent(this, MainActivity::class.java)
            startActivity(regresarH)
        }
    }
}