package com.example.admincafxxwithbook

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admincafxxwithbook.adapter.AllItemAdapter
import com.example.admincafxxwithbook.databinding.ActivityAllItemBinding

class AllItemActivity : AppCompatActivity() {
    private val binding: ActivityAllItemBinding by lazy {
        ActivityAllItemBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        val menuFoodName = listOf("Burger", "Paneer Burger", "Cappuccino", "Espresso", "Cold Coffee")
        val menuFoodPrice = listOf("$10", "$20", "$30", "$40", "$50")
        val menuFoodImage = listOf(
            R.drawable.slider1,
            R.drawable.slider2,
            R.drawable.slider8,
            R.drawable.slider10,
            R.drawable.slider9
        )
        binding.AllItemBackButton.setOnClickListener {
            finish()
        }
        val adapter = AllItemAdapter(
            ArrayList(menuFoodName),
            ArrayList(menuFoodPrice),
            ArrayList(menuFoodImage)
        )
        binding.AllItemRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.AllItemRecyclerView.adapter = adapter
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}