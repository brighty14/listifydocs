package com.example.listifydocs

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageButton

class JobApplicationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_job_application)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btn_ssc).setOnClickListener {
            startActivity(Intent(this, SSCActivity::class.java))
        }

        findViewById<Button>(R.id.btn_rrb).setOnClickListener {
            startActivity(Intent(this, RRBActivity::class.java))
        }

        findViewById<Button>(R.id.btn_ibps).setOnClickListener {
            startActivity(Intent(this, IBPSActivity::class.java))
        }

        findViewById<Button>(R.id.btn_tnpsc).setOnClickListener {
            startActivity(Intent(this, TNPSCActivity::class.java))
        }

        findViewById<Button>(R.id.btn_agnipath).setOnClickListener {
            startActivity(Intent(this, AGNIActivity::class.java))
        }

        findViewById<Button>(R.id.btn_tet).setOnClickListener {
            startActivity(Intent(this, TETActivity::class.java))
        }

    }
}
