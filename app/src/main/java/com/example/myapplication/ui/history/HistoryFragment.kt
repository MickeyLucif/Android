package com.example.myapplication.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.HabitStorage
import com.example.myapplication.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // переход на экран привычек
        binding.bottomMenuHabits.setOnClickListener {
            findNavController().navigate(R.id.action_historyFragment_to_habitsFragment)
        }

        // кнопка "+"
        binding.btnAddHabit.setOnClickListener {
            findNavController().navigate(R.id.action_historyFragment_to_habitsFragment)
        }

        updateCounters()
    }

    override fun onResume() {
        super.onResume()
        updateCounters()
    }

    private fun updateCounters() {
        val habits = HabitStorage.habits

        val total = habits.size
        val regular = habits.count { it.category == "Регулярна" }
        val bad = habits.count { it.category == "Шкідлива" }
        val once = habits.count { it.category == "Одноразова" }

        binding.tvTotalCount.text = total.toString()
        binding.tvRegularCount.text = regular.toString()
        binding.tvBadCount.text = bad.toString()
        binding.tvOnceCount.text = once.toString()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}
