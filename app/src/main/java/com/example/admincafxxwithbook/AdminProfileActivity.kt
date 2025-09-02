package com.example.admincafxxwithbook

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.admincafxxwithbook.databinding.ActivityAdminProfileBinding

class AdminProfileActivity : AppCompatActivity() {
    private val binding: ActivityAdminProfileBinding by lazy {
        ActivityAdminProfileBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.nameProfile.isEnabled = false
        binding.addressProfile.isEnabled = false
        binding.EmailProfile.isEnabled = false
        binding.PhoneNumberAdmin.isEnabled = false
        binding.PasswordProfile.isEnabled = false
        var isEnabled = false
        binding.ClickHereEditProfile.setOnClickListener {
            isEnabled = !isEnabled
            binding.nameProfile.isEnabled = isEnabled
            binding.addressProfile.isEnabled = isEnabled
            binding.EmailProfile.isEnabled = isEnabled
            binding.PhoneNumberAdmin.isEnabled = isEnabled
            binding.PasswordProfile.isEnabled = isEnabled
            if (isEnabled) {
                binding.nameProfile.requestFocus()
            }
        }
        binding.ProfileBackButton.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}