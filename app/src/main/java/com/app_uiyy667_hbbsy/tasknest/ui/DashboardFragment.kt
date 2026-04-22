package com.app_uiyy667_hbbsy.tasknest.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.app_uiyy667_hbbsy.tasknest.R
import com.app_uiyy667_hbbsy.tasknest.databinding.FragmentDashboardBinding
import java.text.SimpleDateFormat
import java.util.*

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val priorityAdapter = PriorityTaskAdapter { task ->
            val bundle = Bundle().apply { putInt("taskId", task.id) }
            findNavController().navigate(R.id.TaskDetailFragment, bundle)
        }
        binding.rvPriorityTasks.apply {
            adapter = priorityAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        val todayAdapter = TodayTaskAdapter(
            onTaskClick = { task ->
                val bundle = Bundle().apply { putInt("taskId", task.id) }
                findNavController().navigate(R.id.TaskDetailFragment, bundle)
            },
            onTaskCheckedChange = { task, isChecked ->
                viewModel.update(task.copy(isCompleted = isChecked))
            }
        )
        binding.rvTodayTasks.apply {
            adapter = todayAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.allTasks.observe(viewLifecycleOwner) { tasks ->
            val completedCount = tasks.count { it.isCompleted }
            binding.tvCompletedCount.text = "$completedCount / ${tasks.size}"
            if (tasks.isNotEmpty()) {
                binding.progressCompleted.progress = (completedCount * 100) / tasks.size
                
                val nextTask = tasks.filter { !it.isCompleted }.minByOrNull { it.dueDate }
                if (nextTask != null) {
                    val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
                    binding.tvNextDeadline.text = sdf.format(Date(nextTask.dueDate))
                } else {
                    binding.tvNextDeadline.text = "No pending tasks"
                }
            } else {
                binding.progressCompleted.progress = 0
                binding.tvNextDeadline.text = "None"
            }

            priorityAdapter.submitList(tasks.filter { it.priority.lowercase() == "high" }.take(3))
            todayAdapter.submitList(tasks.take(5))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
