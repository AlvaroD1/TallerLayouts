package com.example.appactividadclase

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ExerciseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_exercise)

        val layoutId = intent.getIntExtra(EXTRA_LAYOUT_ID, 0)
        if (layoutId !in EXERCISE_LAYOUTS) {
            finish()
            return
        }

        LayoutInflater.from(this).inflate(
            layoutId,
            findViewById<FrameLayout>(R.id.exerciseContainer),
            true
        )

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.exerciseRoot)) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }

        findViewById<Button>(R.id.buttonBackToMenu).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_LAYOUT_ID = "exercise_layout_id"

        @LayoutRes
        private val EXERCISE_LAYOUTS = setOf(
            R.layout.exercise1,
            R.layout.exercise2,
            R.layout.exercise3,
            R.layout.exercise4,
            R.layout.exercise5
        )
    }
}
