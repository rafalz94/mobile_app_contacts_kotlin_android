package com.example.app1rz

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.app1rz.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonShowNumber.setOnClickListener {
            val number = binding.editTextPhone.text.toString()
            Toast.makeText(applicationContext, "Wprowadzony numer: $number", Toast.LENGTH_LONG).show()
        }
    }
}
