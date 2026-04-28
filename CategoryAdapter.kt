package com.example.budgetapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.budgetapp.databinding.CategoryItemBinding
import com.example.budgetapp.model.CategoryEntity

class CategoryAdapter(private var items: List<CategoryEntity>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(val binding: CategoryItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = CategoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = items[position]
        holder.binding.tvCategoryName.text = category.name
        holder.binding.tvCategoryMeta.text = "Created category #${position + 1}"
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<CategoryEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}
