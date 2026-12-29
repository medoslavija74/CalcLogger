package com.devstream.calclogger

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val engine = MeasurementEngine()
    private var isFirstEntry = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etParamA = findViewById<EditText>(R.id.etParamA)
        val etParamB = findViewById<EditText>(R.id.etParamB)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val tvLogOutput = findViewById<TextView>(R.id.tvLogOutput)

        btnCompute.setOnClickListener {
            val rawA = etParamA.text.toString()
            val rawB = etParamB.text.toString()

            val record = engine.calculateAndLog(rawA, rawB)

            if (record == null) {
                Toast.makeText(this, "Ошибка: введите два положительных числа", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isFirstEntry) {
                tvLogOutput.text = ""
                isFirstEntry = false
            }

            tvLogOutput.append(record.toLogLine() + "\n")
            etParamA.text.clear()
            etParamB.text.clear()
            etParamA.requestFocus()
        }
    }
}
