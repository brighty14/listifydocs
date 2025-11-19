package com.example.listifydocs

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageButton

class GeneralApplicationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_general_application)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btn_passport).setOnClickListener {
            startActivity(Intent(this, PASSActivity::class.java))
        }

        findViewById<Button>(R.id.btn_pancard).setOnClickListener {
            startActivity(Intent(this, PANActivity::class.java))
        }

        findViewById<Button>(R.id.btn_voterid).setOnClickListener {
            startActivity(Intent(this, VOTEActivity::class.java))
        }

        findViewById<Button>(R.id.btn_abha).setOnClickListener {
            startActivity(Intent(this, ABHAActivity::class.java))
        }

        findViewById<Button>(R.id.btn_eshram).setOnClickListener {
            startActivity(Intent(this, ESHRAMActivity::class.java))
        }

        findViewById<Button>(R.id.btn_pf).setOnClickListener {
            startActivity(Intent(this, PFActivity::class.java))
        }
    }
}
