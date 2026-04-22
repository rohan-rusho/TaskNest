package com.app_uiyy667_hbbsy.tasknest.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.data.Task
import com.app_uiyy667_hbbsy.tasknest.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.*

class ManageTaskAdapter(
    private val onTaskClick: (Task) -> Unit,
    private val onTaskCheckedChange: (Task, Boolean) -> Unit
) : ListAdapter<Task, ManageTaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task) {
            binding.tvTaskTitle.text = task.title
            binding.chipCategory.text = task.category
            binding.tvPriority.text = "• ${task.priority}"
            binding.tvStatus.text = if (task.isCompleted) "• Completed" else "• Pending"
            binding.cbDone.isChecked = task.isCompleted
            
            val context = binding.root.context
            when (task.priority.lowercase()) {
                "high" -> binding.tvPriority.setTextColor(context.getColor(R.color.priority_high))
                "medium" -> binding.tvPriority.setTextColor(context.getColor(R.color.priority_medium))
                else -> binding.tvPriority.setTextColor(context.getColor(R.color.priority_low))
            }
            
            binding.root.setOnClickListener { onTaskClick(task) }
            binding.cbDone.setOnCheckedChangeListener { _, isChecked ->
                if (task.isCompleted != isChecked) {
                    onTaskCheckedChange(task, isChecked)
                }
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem == newItem
    }
}
