package com.example.zd2_v4_sagutdinova

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class Login : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        emailInput = findViewById(R.id.email)
        passwordInput = findViewById(R.id.password)

        sharedPref = getSharedPreferences("MyApp", Context.MODE_PRIVATE)
    }

    fun Reg(view: View) {
        val email = emailInput.text.toString()
        val password = passwordInput.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 8) {
            Toast.makeText(this, "Пароль минимум 8 символов", Toast.LENGTH_SHORT).show()
            return
        }

        val savedEmail = sharedPref.getString("email_$email", "")
        if (savedEmail != "") {
            Toast.makeText(this, "Этот email уже зарегистрирован", Toast.LENGTH_SHORT).show()
            return
        }

        val editor = sharedPref.edit()
        editor.putString("email_$email", email)
        editor.putString("pass_$email", password)
        editor.apply()

        Toast.makeText(this, "Регистрация успешна!", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, Home::class.java)
        startActivity(intent)
    }

    fun Sign(view: View) {
        val email = emailInput.text.toString()
        val password = passwordInput.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val savedPassword = sharedPref.getString("pass_$email", "")

        if (savedPassword == password && savedPassword != "") {
            Toast.makeText(this, "Вход выполнен!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        } else {
            Toast.makeText(this, "Неверный email или пароль", Toast.LENGTH_SHORT).show()
        }
    }
}