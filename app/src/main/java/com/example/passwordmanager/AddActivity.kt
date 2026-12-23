package com.example.passwordmanager

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import com.example.passwordmanager.databinding.ActivityAddBinding
import com.example.passwordmanager.ui.PasswordViewModel

class AddActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBinding
    private val viewModel: PasswordViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.passwordInput.doAfterTextChanged { text ->
            val pwd = text?.toString().orEmpty()
            updateStrength(pwd)
        }

        binding.btnSave.setOnClickListener {
            val site = binding.siteInput.text.toString().trim()
            val login = binding.loginInput.text.toString().trim()
            val password = binding.passwordInput.text.toString()

            if (site.isEmpty() || login.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.add(site, login, password)
            finish()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun updateStrength(password: String) {
        if (password.isEmpty()) {
            binding.tvStrength.text = ""
            return
        }
        val score = calculateStrength(password)
        when (score) {
            0 -> {
                binding.tvStrength.text = getString(R.string.strength_weak)
                binding.tvStrength.setTextColor(ContextCompat.getColor(this, R.color.strength_weak))
            }
            1 -> {
                binding.tvStrength.text = getString(R.string.strength_medium)
                binding.tvStrength.setTextColor(ContextCompat.getColor(this, R.color.strength_medium))
            }
            else -> {
                binding.tvStrength.text = getString(R.string.strength_strong)
                binding.tvStrength.setTextColor(ContextCompat.getColor(this, R.color.strength_strong))
            }
        }
    }

    private fun calculateStrength(password: String): Int {
        var score = 0
        if (password.length >= 8) score++
        if (password.any { it.isDigit() }) score++
        if (password.any { it.isLetter() }) score++
        if (password.any { !it.isLetterOrDigit() }) score++
        return when {
            score <= 1 -> 0
            score == 2 -> 1
            else -> 2
        }
    }
}