package com.example.zd2_v4_sagutdinova

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
    }
    fun ToAdd(view: View){
        intent = Intent(this, Add::class.java)
        startActivity(intent)
    }
    fun ToList(view: View){
        intent = Intent(this, TaskList::class.java)
        startActivity(intent)
    }
}