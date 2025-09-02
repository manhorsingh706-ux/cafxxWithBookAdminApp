package com.example.admincafxxwithbook

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admincafxxwithbook.adapter.PendingOrderAdapter
import com.example.admincafxxwithbook.databinding.ActivityPendingOrderBinding

class PendingOrderActivity : AppCompatActivity() {
    private val binding: ActivityPendingOrderBinding by lazy {
        ActivityPendingOrderBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.PendingActivityBackButton.setOnClickListener {
            finish()
        }
        val OrderCustomerName =
            arrayListOf("Dummy 1", "Dummy 2", "Dummy 3", "Dummy 4")
        val OrderQuantityName = arrayListOf("8", "2", "1", "4")
        val OrderImage = arrayListOf(
            R.drawable.slider2,
            R.drawable.slider4,
            R.drawable.slider5,
            R.drawable.slider6
        )
        val adapter = PendingOrderAdapter(OrderCustomerName, OrderQuantityName, OrderImage, this)
        binding.PendingOrderRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.PendingOrderRecyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}