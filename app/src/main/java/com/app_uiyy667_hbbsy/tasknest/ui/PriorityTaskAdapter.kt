package com.app_uiyy667_hbbsy.tasknest.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.data.Task
import com.app_uiyy667_hbbsy.tasknest.databinding.ItemTaskPriorityBinding
import java.text.SimpleDateFormat
import java.util.*

class PriorityTaskAdapter(
    private val onTaskClick: (Task) -> Unit
) : ListAdapter<Task, PriorityTaskAdapter.PriorityViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PriorityViewHolder {
        val binding = ItemTaskPriorityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PriorityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PriorityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PriorityViewHolder(private val binding: ItemTaskPriorityBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task) {
            binding.tvTaskTitle.text = task.title
            binding.tvCategory.text = task.category
            binding.tvPriorityTag.text = task.priority
            
            val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
            binding.tvTime.text = sdf.format(Date(task.dueDate))

            when (task.priority.lowercase()) {
                "high" -> {
                    binding.tvPriorityTag.setBackgroundResource(R.drawable.bg_priority_high)
                    binding.tvPriorityTag.setTextColor(binding.root.context.getColor(R.color.priority_high))
                }
                "medium" -> {
                    binding.tvPriorityTag.setBackgroundResource(R.drawable.bg_priority_medium)
                    binding.tvPriorityTag.setTextColor(binding.root.context.getColor(R.color.priority_medium))
                }
                else -> {
                    binding.tvPriorityTag.setBackgroundResource(R.drawable.bg_priority_low)
                    binding.tvPriorityTag.setTextColor(binding.root.context.getColor(R.color.priority_low))
                }
            }

            binding.root.setOnClickListener { onTaskClick(task) }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem == newItem
    }
}
