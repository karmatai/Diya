package com.example.dis.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.dis.R

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val emailField = findViewById<EditText>(R.id.etRegisterEmail)
        val passwordField = findViewById<EditText>(R.id.etRegisterPassword)
        val confirmPasswordField = findViewById<EditText>(R.id.etRegisterConfirmPassword)
        val signUpBtn = findViewById<Button>(R.id.btnSignUp)
        val textSignInBtn =findViewById<TextView>(R.id.btn_sign_in)

        signUpBtn.setOnClickListener {
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString().trim()
            val confirmPassword = confirmPasswordField.text.toString().trim()

            if(email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if(password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                // Simulate successful signup
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
        textSignInBtn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java ))
            finish()
        }
    }
}
