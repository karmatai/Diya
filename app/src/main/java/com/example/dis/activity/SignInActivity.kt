package com.example.dis.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.dis.R

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        val emailField = findViewById<EditText>(R.id.etEmail)
        val passwordField = findViewById<EditText>(R.id.etPassword)
        val signInBtn = findViewById<Button>(R.id.btnSignIn)
        val signUpText = findViewById<TextView>(R.id.button_sign_up)

        signInBtn.setOnClickListener {
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString().trim()

            if(email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            } else {
                // Simulate successful login
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
            signUpText.setOnClickListener {
                startActivity(Intent(this, SignUpActivity::class.java))
                finish()
            }

    }
}
