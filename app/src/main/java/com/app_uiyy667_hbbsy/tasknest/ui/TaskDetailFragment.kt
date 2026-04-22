package com.app_uiyy667_hbbsy.tasknest.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.data.Task
import com.app_uiyy667_hbbsy.tasknest.databinding.FragmentTaskDetailBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class TaskDetailFragment : Fragment() {
    private var _binding: FragmentTaskDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    
    private var taskId: Int = -1
    private var currentTask: Task? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTaskDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        taskId = arguments?.getInt("taskId", -1) ?: -1
        
        if (taskId != -1) {
            loadTaskData()
        }

        binding.btnEdit.setOnClickListener {
            val bundle = Bundle().apply { putInt("taskId", taskId) }
            findNavController().navigate(R.id.CreateTaskFragment, bundle)
        }

        binding.btnDelete.setOnClickListener { showDeleteConfirmation() }
    }

    private fun loadTaskData() {
        currentTask = viewModel.getTaskById(taskId)
        currentTask?.let {
            binding.tvTaskTitle.text = it.title
            binding.tvTaskDesc.text = it.description
            binding.tvCategoryTag.text = it.category.uppercase()
            binding.chipCategory.text = it.category
            binding.tvPriorityBadge.text = "${it.priority} Priority"
            
            val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            binding.chipDueDate.text = "Due ${sdf.format(Date(it.dueDate))}"
            
            binding.tvStartedDate.text = "Started: ${sdf.format(Date(it.dueDate - 86400000))}" 
            binding.tvDeadlineDate.text = "Deadline: ${sdf.format(Date(it.dueDate))}"
            
            when (it.priority.lowercase()) {
                "high" -> binding.tvPriorityBadge.setTextColor(requireContext().getColor(R.color.priority_high))
                "medium" -> binding.tvPriorityBadge.setTextColor(requireContext().getColor(R.color.priority_medium))
                else -> binding.tvPriorityBadge.setTextColor(requireContext().getColor(R.color.priority_low))
            }
        }
    }

    private fun showDeleteConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Task")
            .setMessage("Are you sure you want to delete this task?")
            .setPositiveButton("Delete") { _, _ ->
                currentTask?.let { viewModel.delete(it) }
                findNavController().popBackStack()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
