package com.example.layouting_iqbal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Menyesuaikan padding dengan status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ambil komponen dari layout
        val inputSuhu = findViewById<EditText>(R.id.inputSuhu)
        val btnToFahrenheit = findViewById<Button>(R.id.btnToFahrenheit)
        val btnToCelsius = findViewById<Button>(R.id.btnToCelsius)
        val txtHasil = findViewById<TextView>(R.id.txtHasil)

        // Tombol konversi ke Fahrenheit
        btnToFahrenheit.setOnClickListener {
            val celsius = inputSuhu.text.toString().toDoubleOrNull()
            if (celsius != null) {
                val fahrenheit = (celsius * 9 / 5) + 32
                txtHasil.text = "$celsius°C = $fahrenheit°F"
            } else {
                txtHasil.text = "Masukkan angka yang valid!"
            }
        }

        // Tombol konversi ke Celsius
        btnToCelsius.setOnClickListener {
            val fahrenheit = inputSuhu.text.toString().toDoubleOrNull()
            if (fahrenheit != null) {
                val celsius = (fahrenheit - 32) * 5 / 9
                txtHasil.text = "$fahrenheit°F = $celsius°C"
            } else {
                txtHasil.text = "Masukkan angka yang valid!"
            }
        }
    }
}
