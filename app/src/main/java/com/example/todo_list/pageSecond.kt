package com.example.todo_list

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.TimePicker
import androidx.appcompat.app.AppCompatActivity

class pageSecond : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.secondpage)

        val input = intent.getStringExtra("input")
        val Day = intent.getStringExtra("Day")
        val month = intent.getStringExtra("Month")
        val year = intent.getStringExtra("year")

        val subBtn = findViewById<Button>(R.id.submitBtn)
        val outputTv = findViewById<TextView>(R.id.outputTv)
        val timepicker = findViewById<TimePicker>(R.id.Timepicker)

        subBtn.setOnClickListener {
            // Get current time values when button is clicked
            val hr = timepicker.hour.toString()
            val min = timepicker.minute.toString()

            outputTv.text = "Task: $input\nOn: $Day/$month/$year\nTime: $hr:$min"
        }
    }
}