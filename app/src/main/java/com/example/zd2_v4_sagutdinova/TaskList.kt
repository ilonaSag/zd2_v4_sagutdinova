package com.example.zd2_v4_sagutdinova

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TaskList : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var database: TaskDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        listView = findViewById(R.id.listView)
        database = TaskDatabase.getDatabase(this)

        showTasks()
    }

    private fun showTasks() {
        val tasks = database.taskDao().getAll()

        val adapter = object : BaseAdapter() {
            override fun getCount(): Int = tasks.size
            override fun getItem(position: Int): Any = tasks[position]
            override fun getItemId(position: Int): Long = position.toLong()

            override fun getView(position: Int, view: View?, parent: ViewGroup): View {

                val itemView = view ?: LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_task, parent, false)

                val task = tasks[position]

                val tvTitle = itemView.findViewById<TextView>(R.id.tvTitle)
                val tvDesc = itemView.findViewById<TextView>(R.id.tvDescription)
                val tvDate = itemView.findViewById<TextView>(R.id.tvDate)
                val btnDelete = itemView.findViewById<Button>(R.id.btnDelete)

                tvTitle.text = task.title
                tvDesc.text = task.description
                tvDate.text = task.date

                btnDelete.setOnClickListener {
                    database.taskDao().delete(task)
                    Toast.makeText(this@TaskList, "Удалено!", Toast.LENGTH_SHORT).show()
                    showTasks()
                }

                return itemView
            }
        }

        listView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        showTasks()
    }
}