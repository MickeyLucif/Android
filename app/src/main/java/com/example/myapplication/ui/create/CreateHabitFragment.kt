package com.example.myapplication.ui.create

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.HabitStorage
import com.example.myapplication.data.model.Habit
import com.example.myapplication.databinding.FragmentCreateHabitBinding

class CreateHabitFragment : Fragment() {

    private var _binding: FragmentCreateHabitBinding? = null
    private val binding get() = _binding!!

    private var selectedCategory = "Регулярна"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupTabs()

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnCreate.setOnClickListener {
            saveHabit()
        }
    }

    private fun setupTabs() {

        fun selectTab(selected: View, others: List<View>, category: String) {
            selected.setBackgroundResource(R.drawable.bg_tab_selected)
            others.forEach { it.setBackgroundResource(R.drawable.bg_tab_unselected) }
            selectedCategory = category
        }

        binding.tabRegular.setOnClickListener {
            selectTab(binding.tabRegular, listOf(binding.tabBad, binding.tabOnce), "Регулярна")
        }

        binding.tabBad.setOnClickListener {
            selectTab(binding.tabBad, listOf(binding.tabRegular, binding.tabOnce), "Шкідлива")
        }

        binding.tabOnce.setOnClickListener {
            selectTab(binding.tabOnce, listOf(binding.tabRegular, binding.tabBad), "Одноразова")
        }
    }

    private fun saveHabit() {
        val title = binding.etTitle.text.toString()
        val description = binding.etDescription.text.toString()

        if (title.isBlank()) {
            binding.etTitle.error = "Введіть назву"
            return
        }

        val habit = Habit(
            id = HabitStorage.habits.size + 1,
            title = title,
            description = description,
            category = selectedCategory
        )

        HabitStorage.habits.add(habit)

        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
