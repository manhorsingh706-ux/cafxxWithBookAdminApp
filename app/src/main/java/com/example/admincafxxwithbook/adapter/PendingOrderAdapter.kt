package com.example.admincafxxwithbook.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.admincafxxwithbook.databinding.PendingOrderItemsBinding

class PendingOrderAdapter(
    private val CustoNane: ArrayList<String>,
    private val CustoQuantity: ArrayList<String>,
    private val CustoImage: ArrayList<Int>,
    private val context: Context
) : RecyclerView.Adapter<PendingOrderAdapter.PendingViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PendingViewHolder {
        val binding =
            PendingOrderItemsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PendingViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PendingViewHolder,
        position: Int
    ) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = CustoNane.size
    inner class PendingViewHolder(private val binding: PendingOrderItemsBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private var isAccepted = false
        fun bind(position: Int) {
            binding.apply {
                CustomerNamePendingOrder.text = CustoNane[position]
                QuantityNumberPending.text = CustoQuantity[position]
                PendingOrderImage.setImageResource(CustoImage[position])
                AcceptButtonPending.apply {
                    if (!isAccepted) {
                        text = "Accept"
                    } else {
                        text = "Dispatch"
                    }
                    setOnClickListener {
                        if (!isAccepted) {
                            text = "Dispatch"
                            isAccepted = true
                            showToastMessage("Order is Accepted!")
                        } else {
                            CustoNane.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                            showToastMessage("Order is Dispatched!")
                        }
                    }
                }
            }

        }

        private fun showToastMessage(message: String) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

        }

    }
}