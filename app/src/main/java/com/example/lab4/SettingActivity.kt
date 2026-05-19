package com.example.lab4

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.PreferenceManager

class SettingActivity : AppCompatActivity() {

    private lateinit var rootLayout: LinearLayout
    private lateinit var btnStatus: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_setting)

        rootLayout = findViewById(R.id.rootLayout)
        btnStatus = findViewById(R.id.btnStatus)

        val btnStartSetting =
            findViewById<Button>(R.id.btnStartSetting)

        btnStartSetting.setOnClickListener {

            supportFragmentManager
                .beginTransaction()
                .replace(
                    R.id.setting_container,
                    SettingFragment()
                )
                .commit()
        }

        updateUI()
    }

    override fun onResume() {
        super.onResume()

        updateUI()
    }

    private fun updateUI() {

        val preferences =
            PreferenceManager.getDefaultSharedPreferences(this)

        val isChecked =
            preferences.getBoolean("change_color", false)

        if (isChecked) {

            rootLayout.setBackgroundColor(Color.RED)

            btnStatus.text = "checked=true"

        } else {

            rootLayout.setBackgroundColor(Color.CYAN)

            btnStatus.text = "checked=false"
        }
    }
}