package com.example.labnav41

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.labnav41.databinding.FragmentBottomNavBinding
import kotlin.jvm.java

class BottomNavFragment : Fragment() {
    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // The host Activity tells us which page it is
        val host = requireActivity() as BottomNavHost
// 1. Highlight the item of the current page (before attaching the listener)
        binding.bottomNav.selectedItemId = host.selectedNavItem
        // 2. Open another page when a different item is tapped
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId != host.selectedNavItem) {
                val target = when (item.itemId) {
                    R.id.nav_profile -> ProfileActivity::class.java
                    R.id.nav_settings -> SettingsActivity::class.java
                    else -> MainActivity::class.java
                }
                val activity = requireActivity()
                activity.startActivity(
                    Intent(requireContext(), target)
                        .addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
                )
                activity.finish()
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    activity.overrideActivityTransition(android.app.Activity.OVERRIDE_TRANSITION_OPEN, 0, 0)
                    activity.overrideActivityTransition(android.app.Activity.OVERRIDE_TRANSITION_CLOSE, 0, 0)
                } else {
                    @Suppress("DEPRECATION")
                    activity.overridePendingTransition(0, 0)
                }
            }
            true
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

