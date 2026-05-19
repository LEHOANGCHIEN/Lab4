package com.example.lab4

import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.File
import java.io.FileReader
import java.io.FileWriter

class ExternalStorageActivity : AppCompatActivity() {

    private val FILE_NAME = "external.txt"

    private lateinit var edtNote: EditText
    private lateinit var btnLuu: Button
    private lateinit var btnDocDuLieu: Button
    private lateinit var tvContent: TextView
    private lateinit var viewStatus: android.view.View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_external_storage)

        edtNote      = findViewById(R.id.edtNote)
        btnLuu       = findViewById(R.id.btnLuu)
        btnDocDuLieu = findViewById(R.id.btnDocDuLieu)
        tvContent    = findViewById(R.id.tvContent)
        viewStatus   = findViewById(R.id.viewStatus)

        // Nút LƯU
        btnLuu.setOnClickListener {
            val text = edtNote.text.toString().trim()
            if (text.isNotEmpty()) {
                ghiFile(text)
            }
        }

        // Nút ĐỌC DỮ LIỆU
        btnDocDuLieu.setOnClickListener {
            tvContent.text = docFile()
        }
    }

    // Lấy đường dẫn file trong External Storage
    private fun getExternalFile(): File {
        val folder = getExternalFilesDir(null)
        return File(folder, FILE_NAME)
    }

    // Ghi file ra External Storage
    private fun ghiFile(data: String) {
        try {
            val file = getExternalFile()
            val fw = FileWriter(file)
            fw.write(data)
            fw.close()
            viewStatus.setBackgroundColor(android.graphics.Color.GREEN)
            Toast.makeText(this, "Dữ liệu đã lưu vào External Storage", Toast.LENGTH_SHORT).show()
            edtNote.setText("")
        } catch (e: Exception) {
            Toast.makeText(this, "Lỗi: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    // Đọc file từ External Storage
    private fun docFile(): String {
        return try {
            val file = getExternalFile()
            if (!file.exists()) return "Không có dữ liệu trong file external.txt"
            val br = BufferedReader(FileReader(file))
            val sb = StringBuilder()
            var line = br.readLine()
            while (line != null) {
                sb.append(line).append("\n")
                line = br.readLine()
            }
            br.close()
            sb.toString().trim()
        } catch (e: Exception) {
            "Không có dữ liệu trong file external.txt"
        }
    }
}