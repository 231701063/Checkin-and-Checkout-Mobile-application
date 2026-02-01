package com.example.ex2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val mainActivity: LinearLayout = findViewById(R.id.main)
        val textView: TextView = findViewById<TextView>(R.id.textView)
        val button: Button = findViewById<Button>(R.id.button)
        val button2: Button = findViewById<Button>(R.id.button2)
        var counter = 0
        button.setOnClickListener {
            counter++
            textView.text = counter.toString()
        }
        button2.setOnClickListener {
            counter--
            textView.text = counter.toString()
        }
    }
}
