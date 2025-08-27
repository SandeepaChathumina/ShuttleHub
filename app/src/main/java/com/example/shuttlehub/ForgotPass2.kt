package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ForgotPass2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgotpass2)

        val verifyBtn = findViewById<TextView>(R.id.verify_btn)

        verifyBtn.setOnClickListener {
            val intent = Intent(this, ForgotPass3::class.java)
            startActivity(intent)
            finish()
        }

        val resendLink = findViewById<TextView>(R.id.resend_link)

        resendLink.setOnClickListener {
            val intent = Intent(this, ForgotPass1::class.java)
            startActivity(intent)
            finish()
        }
    }




}