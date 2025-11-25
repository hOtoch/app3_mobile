package com.example.app3.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.app3.R
import com.example.app3.databinding.SearchScreenBinding

class SearchActivity : AppCompatActivity() {
    private lateinit var binding: SearchScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        supportActionBar?.hide()
        super.onCreate(savedInstanceState)
        binding = SearchScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.root.findViewById<android.widget.Button>(R.id.prevision_button).setOnClickListener {

            val cityName = binding.cityNameInput.text.toString()

            if (cityName.isNotEmpty()) {
                val intent = Intent(this, ReportActivity::class.java)
                intent.putExtra("EXTRA_CITY_NAME", cityName)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, digite uma cidade", Toast.LENGTH_SHORT).show()
            }
        }
    }
}