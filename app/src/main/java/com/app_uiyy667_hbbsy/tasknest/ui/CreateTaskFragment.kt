package com.app_uiyy667_hbbsy.tasknest.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.data.Task
import com.app_uiyy667_hbbsy.tasknest.databinding.FragmentCreateTaskBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class CreateTaskFragment : Fragment() {
    private var _binding: FragmentCreateTaskBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    
    private var selectedDate: Calendar = Calendar.getInstance()
    private var taskId: Int = -1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCreateTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        taskId = arguments?.getInt("taskId", -1) ?: -1
        
        if (taskId != -1) {
            binding.tvTitle.text = "Edit Task"
            binding.btnSave.text = "Update Task"
            loadTaskData()
        }

        binding.btnDueDate.setOnClickListener { showDatePicker() }
        binding.btnCancel.setOnClickListener { findNavController().popBackStack() }
        
        binding.btnSave.setOnClickListener { saveTask() }
    }

    private fun loadTaskData() {
        val task = viewModel.getTaskById(taskId)
        task?.let {
            binding.etTaskTitle.setText(it.title)
            binding.etTaskDesc.setText(it.description)
            selectedDate.timeInMillis = it.dueDate
            updateDateButton()
            
            when (it.category) {
                "Work" -> binding.chipWork.isChecked = true
                "Personal" -> binding.chipPersonal.isChecked = true
                "Finance" -> binding.chipFinance.isChecked = true
            }
            
            when (it.priority) {
                "Low" -> binding.tgPriority.check(R.id.btn_priority_low)
                "Medium" -> binding.tgPriority.check(R.id.btn_priority_medium)
                "High" -> binding.tgPriority.check(R.id.btn_priority_high)
            }
        }
    }

    private fun showDatePicker() {
        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                selectedDate.set(year, month, dayOfMonth)
                updateDateButton()
            },
            selectedDate.get(Calendar.YEAR),
            selectedDate.get(Calendar.MONTH),
            selectedDate.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun updateDateButton() {
        val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        binding.btnDueDate.text = sdf.format(selectedDate.time)
    }

    private fun saveTask() {
        val title = binding.etTaskTitle.text.toString()
        val desc = binding.etTaskDesc.text.toString()
        
        if (title.isBlank()) {
            binding.tilTaskTitle.error = "Title required"
            return
        }

        val category = when (binding.cgCategory.checkedChipId) {
            R.id.chip_work -> "Work"
            R.id.chip_personal -> "Personal"
            R.id.chip_finance -> "Finance"
            else -> "Other"
        }

        val priority = when (binding.tgPriority.checkedButtonId) {
            R.id.btn_priority_low -> "Low"
            R.id.btn_priority_high -> "High"
            else -> "Medium"
        }

        val task = Task(
            id = if (taskId != -1) taskId else 0,
            title = title,
            description = desc,
            category = category,
            priority = priority,
            dueDate = selectedDate.timeInMillis,
            isCompleted = false
        )

        if (taskId != -1) {
            viewModel.update(task)
            Toast.makeText(requireContext(), "Task updated", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.insert(task)
            Toast.makeText(requireContext(), "Task saved", Toast.LENGTH_SHORT).show()
        }
        
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
