package com.example.a20200832

import android.app.Activity
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a20200832.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.switch1.setOnCheckedChangeListener { sw, swchecked ->
            when(swchecked){
                true -> {
                    binding.textView2.visibility = View.VISIBLE
                    binding.radiogroup.visibility = View.VISIBLE
                    binding.btnEnd.visibility = View.VISIBLE
                    binding.btnToStart.visibility = View.VISIBLE
                }
                else -> {
                    binding.textView2.visibility = View.GONE
                    binding.radiogroup.visibility = View.GONE
                    binding.imageView2.setImageDrawable(null)
                    binding.imageView2.visibility = View.GONE
                    binding.btnToStart.visibility = View.GONE
                    binding.btnEnd.visibility = View.GONE
                    binding.radiogroup.clearCheck()
                }
            }
        }

        binding.radiogroup.setOnCheckedChangeListener { radioGroup, checkedID ->
            when(checkedID){
                R.id.radio_oreo -> {
                    binding.imageView2.visibility = View.VISIBLE
                    binding.imageView2.setImageResource(R.drawable.oreo)
                }
                R.id.radio_q -> {
                    binding.imageView2.visibility = View.VISIBLE
                    binding.imageView2.setImageResource(R.drawable.q10)
                }
                R.id.radio_pie -> {
                    binding.imageView2.visibility = View.VISIBLE
                    binding.imageView2.setImageResource(R.drawable.pie)
                }

                else -> {
                    binding.imageView2.setImageDrawable(null)
                    binding.imageView2.visibility = View.GONE
                }
            }
        }

        binding.btnToStart.setOnClickListener {
            binding.textView2.visibility = View.GONE
            binding.radiogroup.visibility = View.GONE
            binding.imageView2.setImageDrawable(null)
            binding.imageView2.visibility = View.GONE
            binding.btnToStart.visibility = View.GONE
            binding.btnEnd.visibility = View.GONE
            binding.radiogroup.clearCheck()
            binding.switch1.isChecked = false
        }

        binding.btnEnd.setOnClickListener {
            finish()
        }
    }
}