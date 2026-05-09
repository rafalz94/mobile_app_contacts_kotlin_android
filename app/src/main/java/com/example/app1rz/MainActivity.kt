package com.example.app1rz

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.app1rz.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "onCreate()")
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonClick.setOnClickListener {
            Log.d("MainActivity", "Kliknięto przycisk 'Kliknij'")
            Toast.makeText(applicationContext, "Kliknięto", Toast.LENGTH_SHORT).show()
            startActivity(Intent(applicationContext, SecondActivity::class.java))
        }

        binding.buttonCount.setOnClickListener {
            mainViewModel.click++
            binding.buttonCount.text = mainViewModel.click.toString()
        }

        binding.buttonList.setOnClickListener {
            Log.d("MainActivity", "Kliknięto przycisk 'Moja pierwsza lista'")
            Toast.makeText(applicationContext, "Kliknięto", Toast.LENGTH_SHORT).show()
            startActivity(Intent(applicationContext, ContactListActivity::class.java))
        }

        if (mainViewModel.click != 0) {
            binding.buttonCount.text = mainViewModel.click.toString()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MainActivity", "onStart()")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MainActivity", "onResume()")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MainActivity", "onPause()")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MainActivity", "onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MainActivity", "onDestroy()")
    }
}