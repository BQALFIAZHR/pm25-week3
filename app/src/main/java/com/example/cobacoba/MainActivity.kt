package com.example.cobacoba

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        try {
            val inputName = findViewById<EditText>(R.id.inputName)
            val btnHello = findViewById<Button>(R.id.btnHello)
            val txtResult = findViewById<TextView>(R.id.txtResult)

            btnHello.setOnClickListener {
                val name = inputName.text.toString()
                if (name.isNotEmpty()) {
                    txtResult.text = "Hello, $name"
                } else {
                    Toast.makeText(this, "Masukkan nama dulu!", Toast.LENGTH_SHORT).show()
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Ada masalah pada ID Layout", Toast.LENGTH_LONG).show()
        }
    }
}