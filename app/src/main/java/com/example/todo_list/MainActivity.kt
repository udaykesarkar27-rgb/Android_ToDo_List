package com.example.todo_list

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val inputTv = findViewById<EditText>(R.id.inputTv)
        val datePicker = findViewById<DatePicker>(R.id.datepicker)
        val nxttBtn = findViewById<Button>(R.id.nxttbtn)

        nxttBtn.setOnClickListener {

            val task = inputTv.text.toString()
            val day = datePicker.dayOfMonth.toString()
            val month = (datePicker.month ).toString()
            val year = datePicker.year.toString()

            val intent = Intent(this, pageSecond::class.java).apply {
                putExtra("input", task)
                putExtra("Day", day)
                putExtra("Month", month)
                putExtra("year", year)
            }
            startActivity(intent)
        }
    }
}