package com.example.caapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var e1: EditText
    lateinit var e2: EditText
    lateinit var e3: EditText
    lateinit var b1: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        e1 = findViewById(R.id.e1)
        e2 = findViewById(R.id.e2)
        e3 = findViewById(R.id.e3)
        b1 = findViewById(R.id.b1)

        b1.setOnClickListener {

            if (e1.text.isEmpty() || e2.text.isEmpty() || e3.text.isEmpty()) {
                Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val a = e1.text.toString().toDouble()
            val b = e2.text.toString().toDouble()
            val c = e3.text.toString().toDouble()
            val s = ((a + b + c) / 3.0)
            Toast.makeText(this, "Your CGPA is $s", Toast.LENGTH_SHORT).show()
        }
    }
}
