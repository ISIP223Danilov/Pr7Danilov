package com.example.passwordmanager

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.widget.doAfterTextChanged
import com.example.passwordmanager.databinding.ActivityPinBinding

class PinActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPinBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val prefs = getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)
        val isDark = prefs.getBoolean("dark", false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDark) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)

        binding = ActivityPinBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.pinInput.doAfterTextChanged { text ->
            val value = text?.toString().orEmpty()
            if (value.length == 4 && value.all { it.isDigit() }) {
                binding.pinLayout.error = null
                goToList()
            } else {
                binding.pinLayout.error = null
            }
        }

        binding.pinInput.setOnEditorActionListener { _, _, _ ->
            val value = binding.pinInput.text?.toString().orEmpty()
            if (value.length == 4 && value.all { it.isDigit() }) {
                goToList()
                true
            } else {
                binding.pinLayout.error = getString(R.string.pin_error)
                true
            }
        }
    }

    private fun goToList() {
        val intent = Intent(this, ListActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}