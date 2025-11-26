package com.example.myapplication.ui.habits

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.data.HabitStorage
import com.example.myapplication.databinding.FragmentHabitsBinding

class HabitsFragment : Fragment() {

    private var _binding: FragmentHabitsBinding? = null
    private val binding get() = _binding!!

    private val adapter = HabitsAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHabitsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        updateList()

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnAddHabit.setOnClickListener {
            findNavController().navigate(R.id.action_habitsFragment_to_createHabitFragment)
        }
    }

    private fun setupRecycler() {
        binding.habitsRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.habitsRecycler.adapter = adapter
    }

    private fun updateList() {
        adapter.submitList(HabitStorage.habits)
    }

    override fun onResume() {
        super.onResume()
        updateList()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
