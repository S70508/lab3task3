package com.example.s70508_lab3_task

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import android.widget.CompoundButton
import android.widget.SeekBar
import com.example.s70508_lab3_task.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShoutMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        // Text change listener
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Switch listener
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        // CheckBox listener for Shout Mode
        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
            isShoutMode = isChecked
            if (isShoutMode) {
                // Convert current greeting to uppercase
                val currentGreeting = binding.txtGreeting.text.toString()
                if (currentGreeting.isNotEmpty()) {
                    binding.txtGreeting.text = currentGreeting.uppercase()
                }
            } else {
                // Return to normal case
                updateGreeting()
            }
        }

        // SeekBar listener for text size
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // This function runs every time the user moves the SeekBar
                val size = if (progress < 12) {
                    12f  // Minimum size of 12sp
                } else {
                    progress.toFloat()  // Use the progress value as text size
                }

                // Apply the computed size to the greeting TextView
                binding.txtGreeting.textSize = size
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Required by interface but no action needed
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Required by interface but no action needed
            }
        })

        // Button listener
        binding.btnHello.setOnClickListener {
            if (currentName.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
            } else {
                updateGreeting()
            }
        }
    }

    private fun updateStatusText() {
        binding.txtStatus.text = if (isGreetingEnabled) {
            "Greeting is enabled"
        } else {
            "Greeting is disabled"
        }
    }

    private fun updateGreeting() {
        val greeting = when {
            isGreetingEnabled && currentName.isNotEmpty() -> "Hello, $currentName!"
            isGreetingEnabled && currentName.isEmpty() -> "Please type your name"
            else -> ""
        }

        // Apply shout mode if enabled
        binding.txtGreeting.text = if (isShoutMode && greeting.isNotEmpty()) {
            greeting.uppercase()
        } else {
            greeting
        }
    }
}