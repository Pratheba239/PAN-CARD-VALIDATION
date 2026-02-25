package com.example.validationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.etPan)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val pan = etPan.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            // i) Check if fields are empty
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Both fields should not be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) PAN validation (10 alphanumeric characters)
            val panPattern = Regex("^[A-Z0-9]{10}$")
            if (!panPattern.matches(pan)) {
                etPan.error = "PAN must be 10 alphanumeric characters"
                return@setOnClickListener
            }

            // iii) Pincode validation (6 digit numeric)
            val pinPattern = Regex("^[0-9]{6}$")
            if (!pinPattern.matches(pincode)) {
                etPincode.error = "Pincode must be 6 digits"
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
        }
    }
}