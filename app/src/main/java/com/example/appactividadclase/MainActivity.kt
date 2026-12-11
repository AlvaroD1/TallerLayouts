package com.example.appactividadclase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        irVentanaHome()
    }

    fun irVentanaHome(){
        val btn3 = findViewById<Button>(R.id.button)
        btn3.setOnClickListener {
            val irHome2 = Intent(this, home2::class.java)
            startActivity(irHome2)
        }
    }
}
