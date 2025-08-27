package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboard2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboard2)

        val skipBtn = findViewById<Button>(R.id.skip_btn)

        skipBtn.setOnClickListener {
            val intent = Intent(this, Onboard3::class.java)
            startActivity(intent)
            finish()
        }


    }
}