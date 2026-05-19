package com.example.lab4

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SharedPrefLoginActivity : AppCompatActivity() {

    private lateinit var edtUsername: EditText
    private lateinit var edtPassword: EditText
    private lateinit var chkRemember: CheckBox
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shared_pref_login)

        edtUsername = findViewById(R.id.edtUsername)
        edtPassword = findViewById(R.id.edtPassword)
        chkRemember = findViewById(R.id.chkRemember)
        btnLogin = findViewById(R.id.btnLogin)

        val sharedPreferences = getSharedPreferences("LOGIN_PREF", Context.MODE_PRIVATE)

        val savedUsername = sharedPreferences.getString("USERNAME", "")
        val savedPassword = sharedPreferences.getString("PASSWORD", "")
        val savedRemember = sharedPreferences.getBoolean("REMEMBER", false)

        edtUsername.setText(savedUsername)
        edtPassword.setText(savedPassword)
        chkRemember.isChecked = savedRemember

        btnLogin.setOnClickListener {

            val username = edtUsername.text.toString()
            val password = edtPassword.text.toString()

            val editor = sharedPreferences.edit()

            if (chkRemember.isChecked) {
                editor.putString("USERNAME", username)
                editor.putString("PASSWORD", password)
                editor.putBoolean("REMEMBER", true)
            } else {
                editor.clear()
            }

            editor.apply()

            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show()
        }
    }
}