package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)


        val loginBtn = findViewById<Button>(R.id.login_btn)

        loginBtn.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }

        val signupLink = findViewById<TextView>(R.id.signup_link)

        signupLink.setOnClickListener {
            val intent = Intent(this, Signup::class.java)
            startActivity(intent)
            finish()
        }

        val forgotPass = findViewById<TextView>(R.id.forgot_pass)

        forgotPass.setOnClickListener {
            val intent = Intent(this, ForgotPass1::class.java)
            startActivity(intent)
            finish()
        }


    }
}