package com.example.lab4

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class InternalStorageActivity : AppCompatActivity() {

    // Tên file lưu trong bộ nhớ trong
    private val FILE_NAME = "ghichu.txt"

    private lateinit var edtNote: EditText
    private lateinit var btnThem: Button
    private lateinit var btnCapNhat: Button
    private lateinit var tvContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_internal_storage)

        // Ánh xạ view
        edtNote    = findViewById(R.id.edtNote)
        btnThem    = findViewById(R.id.btnThem)
        btnCapNhat = findViewById(R.id.btnCapNhat)
        tvContent  = findViewById(R.id.tvContent)

        // Hiển thị nội dung file khi mở màn hình
        tvContent.text = docFile()

        // Nút THÊM: ghi đè (xóa nội dung cũ, ghi mới)
        btnThem.setOnClickListener {
            val text = edtNote.text.toString().trim()
            if (text.isNotEmpty()) {
                ghiFile(text, Context.MODE_PRIVATE)
                tvContent.text = docFile()
                edtNote.setText("")
            }
        }

        // Nút CẬP NHẬT: ghi nối thêm vào cuối file
        btnCapNhat.setOnClickListener {
            val text = edtNote.text.toString().trim()
            if (text.isNotEmpty()) {
                ghiFile("\n$text", Context.MODE_APPEND)
                tvContent.text = docFile()
                edtNote.setText("")
            }
        }
    }

    // Ghi dữ liệu vào Internal Storage
    private fun ghiFile(data: String, mode: Int) {
        try {
            val fos = openFileOutput(FILE_NAME, mode)
            fos.write(data.toByteArray())
            fos.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Đọc dữ liệu từ Internal Storage
    private fun docFile(): String {
        return try {
            val fis = openFileInput(FILE_NAME)
            val br = BufferedReader(InputStreamReader(fis))
            val sb = StringBuilder()
            var line = br.readLine()
            while (line != null) {
                sb.append(line).append("\n")
                line = br.readLine()
            }
            fis.close()
            sb.toString().trim()
        } catch (e: Exception) {
            // File chưa tồn tại lần đầu
            "Chưa có ghi chú nào."
        }
    }
}