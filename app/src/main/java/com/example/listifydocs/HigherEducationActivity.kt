package com.example.listifydocs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class HigherEducationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_higher_education)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        findViewById<Button>(R.id.btn_neet).setOnClickListener {
            startActivity(Intent(this, NEETActivity::class.java))
        }

        findViewById<Button>(R.id.btn_jee).setOnClickListener {
            startActivity(Intent(this, JEEActivity::class.java))
        }

        findViewById<Button>(R.id.btn_cuet).setOnClickListener {
            startActivity(Intent(this, CUETActivity::class.java))
        }

        findViewById<Button>(R.id.btn_clat).setOnClickListener {
            startActivity(Intent(this, CLATActivity::class.java))
        }

        findViewById<Button>(R.id.btn_cat).setOnClickListener {
            startActivity(Intent(this, CATActivity::class.java))
        }

        findViewById<Button>(R.id.btn_nift).setOnClickListener {
            startActivity(Intent(this, NIFTActivity::class.java))
        }
    }
}
