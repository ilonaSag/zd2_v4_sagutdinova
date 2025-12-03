package com.example.zd2_v4_sagutdinova

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class Add : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val titleInput = findViewById<EditText>(R.id.email)
        val descInput = findViewById<EditText>(R.id.password)
        val addButton = findViewById<Button>(R.id.btnReg)

        addButton.setOnClickListener {
            val database = TaskDatabase.getDatabase(this)

            val title = titleInput.text.toString()
            val description = descInput.text.toString()

            if (title.isEmpty()) {
                Toast.makeText(this, "Введите название", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val date = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())

            val task = Task(
                title = title,
                description = description,
                date = date
            )

            database.taskDao().insert(task)

            Toast.makeText(this, "Задача добавлена!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}