package com.example.admincafxxwithbook.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.admincafxxwithbook.databinding.DeliveryItemBinding

class DeliveryAdapter(
    private val customerName: ArrayList<String>,
    private val MoneyStatus: ArrayList<String>
) : RecyclerView.Adapter<DeliveryAdapter.DeliveryAdapterViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DeliveryAdapterViewHolder {
        val binding =
            DeliveryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DeliveryAdapterViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: DeliveryAdapterViewHolder,
        position: Int
    ) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerName.size
    inner class DeliveryAdapterViewHolder(private val binding: DeliveryItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                CustomerNameDel.text = customerName[position]
                NotReceivedDel.text = MoneyStatus[position]
                val colorMap = mapOf(
                    "Received" to Color.GREEN,
                    "Not Received" to Color.RED,
                    "Pending" to Color.GRAY
                )
                NotReceivedDel.setTextColor(colorMap[MoneyStatus[position]] ?: Color.BLACK)
                StatusColorDel.backgroundTintList =
                    ColorStateList.valueOf(colorMap[MoneyStatus[position]] ?: Color.BLACK)
            }
        }

    }
}