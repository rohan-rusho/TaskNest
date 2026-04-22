package com.app_uiyy667_hbbsy.tasknest.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.databinding.ItemCategoryBinding

data class CategorySummary(val name: String, val taskCount: Int)

class CategoryAdapter(
    private val onCategoryClick: (String) -> Unit
) : ListAdapter<CategorySummary, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: CategorySummary) {
            binding.tvCategoryName.text = category.name
            binding.tvTaskCount.text = "${category.taskCount} tasks"
            
            when (category.name) {
                "Work" -> binding.ivCategoryIcon.setImageResource(R.drawable.ic_tasks)
                "Personal" -> binding.ivCategoryIcon.setImageResource(R.drawable.ic_dashboard)
                "Finance" -> binding.ivCategoryIcon.setImageResource(R.drawable.ic_categories)
                else -> binding.ivCategoryIcon.setImageResource(R.drawable.ic_categories)
            }
            
            binding.root.setOnClickListener { onCategoryClick(category.name) }
        }
    }

    class CategoryDiffCallback : DiffUtil.ItemCallback<CategorySummary>() {
        override fun areItemsTheSame(oldItem: CategorySummary, newItem: CategorySummary): Boolean = oldItem.name == newItem.name
        override fun areContentsTheSame(oldItem: CategorySummary, newItem: CategorySummary): Boolean = oldItem == newItem
    }
}
