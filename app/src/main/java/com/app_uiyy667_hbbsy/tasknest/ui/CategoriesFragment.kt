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
import com.app_uiyy667_hbbsy.tasknest.databinding.FragmentCategoriesBinding

class CategoriesFragment : Fragment() {
    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = CategoryAdapter { _ ->
            findNavController().navigate(R.id.TasksFragment)
        }

        binding.rvCategories.apply {
            this.adapter = adapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.allTasks.observe(viewLifecycleOwner) { tasks ->
            val categories = tasks.groupBy { it.category }.map { CategorySummary(it.key, it.value.size) }
            adapter.submitList(categories)
            
            binding.tvCategoryCount.text = "${categories.size} Categories"
            binding.tvTotalTasks.text = tasks.size.toString()
            binding.tvActiveProjects.text = (categories.size / 2).toString()
        }
        
        binding.btnAddCategory.setOnClickListener {
            findNavController().navigate(R.id.CreateTaskFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
