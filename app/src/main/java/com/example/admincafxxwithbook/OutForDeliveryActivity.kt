package com.example.admincafxxwithbook

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admincafxxwithbook.adapter.DeliveryAdapter
import com.example.admincafxxwithbook.databinding.ActivityOutForDeliveryBinding

class OutForDeliveryActivity : AppCompatActivity() {
    private val binding: ActivityOutForDeliveryBinding by lazy {
        ActivityOutForDeliveryBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.OutForDelBackButton.setOnClickListener {
            finish()
        }
        val customerNameShow =
            arrayListOf("Dummy 1", "Dummy 2", "Dummy 3", "Dummy 4")
        val customerMoneyList = arrayListOf("Received", "Not Received", "Pending", "Received")
        val adapter = DeliveryAdapter(customerNameShow, customerMoneyList)
        binding.OutForDelRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.OutForDelRecyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}