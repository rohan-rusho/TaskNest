package com.app_uiyy667_hbbsy.tasknest

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.app_uiyy667_hbbsy.tasknest.databinding.ActivityMainBinding
import com.app_uiyy667_hbbsy.tasknest.databinding.LayoutCustomBottomNavBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var bottomNavBinding: LayoutCustomBottomNavBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bottomNavBinding = LayoutCustomBottomNavBinding.bind(binding.bottomNav.root)

        setSupportActionBar(binding.toolbar)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.DashboardFragment,
                R.id.TasksFragment,
                R.id.CategoriesFragment,
                R.id.SettingsFragment
            ),
            binding.drawerLayout
        )

        binding.toolbar.setupWithNavController(navController, appBarConfiguration)
        binding.navView.setupWithNavController(navController)

        // Force drawer close on selection and ensure navigation happens
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            val handled = when (menuItem.itemId) {
                R.id.DashboardFragment -> {
                    navController.navigate(R.id.DashboardFragment)
                    true
                }
                R.id.TasksFragment -> {
                    navController.navigate(R.id.TasksFragment)
                    true
                }
                R.id.CategoriesFragment -> {
                    navController.navigate(R.id.CategoriesFragment)
                    true
                }
                R.id.SettingsFragment -> {
                    navController.navigate(R.id.SettingsFragment)
                    true
                }
                else -> false
            }
            if (handled) {
                binding.drawerLayout.closeDrawers()
            }
            handled
        }

        setupCustomBottomNav()

        navController.addOnDestinationChangedListener { _, destination, _ ->
            updateBottomNavSelection(destination.id)
            if (destination.id == R.id.CreateTaskFragment || destination.id == R.id.TaskDetailFragment) {
                binding.bottomNav.root.visibility = View.GONE
                binding.fabAdd.visibility = View.GONE
            } else {
                binding.bottomNav.root.visibility = View.VISIBLE
                binding.fabAdd.visibility = View.VISIBLE
            }
        }

        binding.fabAdd.setOnClickListener {
            navController.navigate(R.id.CreateTaskFragment)
        }
    }

    private fun setupCustomBottomNav() {
        bottomNavBinding.navDashboard.setOnClickListener {
            navController.navigate(R.id.DashboardFragment)
        }
        bottomNavBinding.navTasks.setOnClickListener {
            navController.navigate(R.id.TasksFragment)
        }
        bottomNavBinding.navCategories.setOnClickListener {
            navController.navigate(R.id.CategoriesFragment)
        }
        bottomNavBinding.navSettings.setOnClickListener {
            navController.navigate(R.id.SettingsFragment)
        }
    }

    private fun updateBottomNavSelection(destinationId: Int) {
        // Reset all
        resetBottomNavItem(bottomNavBinding.navDashboard, bottomNavBinding.ivDashboard, bottomNavBinding.tvDashboard)
        resetBottomNavItem(bottomNavBinding.navTasks, bottomNavBinding.ivTasks, bottomNavBinding.tvTasks)
        resetBottomNavItem(bottomNavBinding.navCategories, bottomNavBinding.ivCategories, bottomNavBinding.tvCategories)
        resetBottomNavItem(bottomNavBinding.navSettings, bottomNavBinding.ivSettings, bottomNavBinding.tvSettings)

        // Set active
        when (destinationId) {
            R.id.DashboardFragment -> setActiveBottomNavItem(bottomNavBinding.navDashboard, bottomNavBinding.ivDashboard, bottomNavBinding.tvDashboard)
            R.id.TasksFragment -> setActiveBottomNavItem(bottomNavBinding.navTasks, bottomNavBinding.ivTasks, bottomNavBinding.tvTasks)
            R.id.CategoriesFragment -> setActiveBottomNavItem(bottomNavBinding.navCategories, bottomNavBinding.ivCategories, bottomNavBinding.tvCategories)
            R.id.SettingsFragment -> setActiveBottomNavItem(bottomNavBinding.navSettings, bottomNavBinding.ivSettings, bottomNavBinding.tvSettings)
        }
    }

    private fun resetBottomNavItem(layout: View, icon: android.widget.ImageView, text: android.widget.TextView) {
        layout.background = null
        icon.setColorFilter(getColor(R.color.text_secondary))
        text.setTextColor(getColor(R.color.text_secondary))
    }

    private fun setActiveBottomNavItem(layout: View, icon: android.widget.ImageView, text: android.widget.TextView) {
        layout.setBackgroundResource(R.drawable.bg_nav_pill)
        icon.setColorFilter(getColor(R.color.primary))
        text.setTextColor(getColor(R.color.primary))
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
