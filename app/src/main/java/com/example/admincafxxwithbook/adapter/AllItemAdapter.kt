package com.example.admincafxxwithbook.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.admincafxxwithbook.databinding.ItemItemBinding

class AllItemAdapter(
    private val menuItemName: ArrayList<String>,
    private val menuItemPrice: ArrayList<String>,
    private val menuItemImage: ArrayList<Int>
) : RecyclerView.Adapter<AllItemAdapter.AddItemViewHolder>() {

    private val itemQuantities = IntArray(menuItemName.size) { 1 }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddItemViewHolder {
        val binding = ItemItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AddItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AddItemViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = menuItemName.size

    inner class AddItemViewHolder(private val binding: ItemItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.apply {
                val quantity = itemQuantities[position]
                FoodItemNameAdminAll.text = menuItemName[position]
                FoodItemPriceAdminAll.text = menuItemPrice[position]
                FoodImageViewAdminAll.setImageResource(menuItemImage[position])
                NoOfQuantityAdmin.text = quantity.toString()

                minusButtonAdmin.setOnClickListener {
                    decreaseQuantity(position)
                }

                plusButtonAdmin.setOnClickListener {
                    increaseQuantity(position)
                }

                deleteButtonAdmin.setOnClickListener {
                    deleteItem(position)
                }
            }
        }

        private fun decreaseQuantity(position: Int) {
            if (itemQuantities[position] > 1) {
                itemQuantities[position]--
                binding.NoOfQuantityAdmin.text = itemQuantities[position].toString()
            }
        }

        private fun increaseQuantity(position: Int) {
            if (itemQuantities[position] < 10) {
                itemQuantities[position]++
                binding.NoOfQuantityAdmin.text = itemQuantities[position].toString()
            }
        }

        private fun deleteItem(position: Int) {
            if (position in 0 until menuItemName.size) {
                // Remove items from all arrays
                menuItemName.removeAt(position)
                menuItemPrice.removeAt(position)
                menuItemImage.removeAt(position)

                // Create a new quantities list without the deleted item
                val newQuantities = itemQuantities.filterIndexed { index, _ -> index != position }.toIntArray()

                // Clear and update the original array (we need to handle this differently)
                // Since we can't resize the original array, we'll use a different approach
                for (i in position until itemQuantities.size - 1) {
                    itemQuantities[i] = itemQuantities[i + 1]
                }

                notifyItemRemoved(position)
                notifyItemRangeChanged(position, itemCount)
            }
        }
    }
}