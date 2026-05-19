package com.example.lab4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnI1  = findViewById<Button>(R.id.btnI1)
        val btnI2  = findViewById<Button>(R.id.btnI2)
        val btnII  = findViewById<Button>(R.id.btnII)
        val btnIII = findViewById<Button>(R.id.btnIII)
        val btnIV1 = findViewById<Button>(R.id.btnIV1)
        val btnIV2 = findViewById<Button>(R.id.btnIV2)

        btnI1.setOnClickListener {
            startActivity(Intent(this, SharedPrefLoginActivity::class.java))
        }

        btnI2.setOnClickListener {
            startActivity(Intent(this, SettingActivity::class.java))
        }

        // ✅ Bài II - Internal Storage
        btnII.setOnClickListener {
            startActivity(Intent(this, InternalStorageActivity::class.java))
        }


         btnIII.setOnClickListener {
             startActivity(Intent(this, ExternalStorageActivity::class.java))
         }

        // btnIV1.setOnClickListener {
        //     startActivity(Intent(this, SQLiteCRUDActivity::class.java))
        // }

        // btnIV2.setOnClickListener {
        //     startActivity(Intent(this, SQLiteLoginActivity::class.java))
        // }
    }
}