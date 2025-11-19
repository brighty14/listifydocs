package com.example.listifydocs

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)



        findViewById<LinearLayout>(R.id.card_job).setOnClickListener {
            startActivity(Intent(this, JobApplicationActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.card_education).setOnClickListener {
            startActivity(Intent(this, HigherEducationActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.card_general).setOnClickListener {
            startActivity(Intent(this, GeneralApplicationActivity::class.java))
        }

    }
}
