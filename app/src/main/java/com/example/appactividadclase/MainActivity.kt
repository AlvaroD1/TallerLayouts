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

        conectarEjercicios()
        irVentanaHome()
    }

    private fun conectarEjercicios() {
        val ejercicios = listOf(
            R.id.buttonExercise1 to R.layout.exercise1,
            R.id.buttonExercise2 to R.layout.exercise2,
            R.id.buttonExercise3 to R.layout.exercise3,
            R.id.buttonExercise4 to R.layout.exercise4,
            R.id.buttonExercise5 to R.layout.exercise5
        )

        ejercicios.forEach { (buttonId, layoutId) ->
            findViewById<Button>(buttonId).setOnClickListener {
                val intent = Intent(this, ExerciseActivity::class.java)
                    .putExtra(ExerciseActivity.EXTRA_LAYOUT_ID, layoutId)
                startActivity(intent)
            }
        }
    }

    private fun irVentanaHome() {
        val btn3 = findViewById<Button>(R.id.button)
        btn3.setOnClickListener {
            val irHome2 = Intent(this, home2::class.java)
            startActivity(irHome2)
        }
    }
}
