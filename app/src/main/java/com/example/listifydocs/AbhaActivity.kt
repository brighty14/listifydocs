package com.example.listifydocs

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity


class ABHAActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abha_details)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

}