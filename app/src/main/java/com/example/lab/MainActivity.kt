package com.example.lab

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lab.databinding.Lab1Binding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: Lab1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = Lab1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val name = binding.edtName.text.toString().trim()
            val email = binding.edtEmail.text.toString().trim()
            val password = binding.edtPassword.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()

                // Chuyển từ Lab 1 (MainActivity) sang Lab 2 (Lab2Activity)
                val intent = Intent(this, Lab2Activity::class.java)
                startActivity(intent)

                // (Tùy chọn) Đóng MainActivity nếu không muốn bấm Back quay lại màn đăng ký
                // finish()
            }
        }
    }
}