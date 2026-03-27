package com.example.user_id

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val nameInput = findViewById<EditText>(R.id.nameField)
        val idInput = findViewById<EditText>(R.id.idField)
        val button = findViewById<Button>(R.id.checkBtn)
        val resultText = findViewById<TextView>(R.id.msgBox)
        button.setOnClickListener {
            val userName = nameInput.text.toString().trim()
            val userId = idInput.text.toString().trim()
            if (userName.length == 0 || userId.length == 0) {
                resultText.text = "Please fill both fields"
                return@setOnClickListener
            }
            var nameValid = true
            for (ch in userName) {
                if (!ch.isLetter() && ch != ' ') {
                    nameValid = false
                    break
                }
            }
            if (!nameValid) {
                resultText.text = "Name should contain only letters"
                return@setOnClickListener
            }
            if (userId.length != 4) {
                resultText.text = "ID must be 4 digits"
                return@setOnClickListener
            }
            var idValid = true
            for (c in userId) {
                if (!c.isDigit()) {
                    idValid = false
                    break
                }
            }
            if (!idValid) {
                resultText.text = "ID should be numeric"
                return@setOnClickListener
            }
            resultText.text = "Valid Details"
        }
    }
}