package com.example.myapplication.ui.habits

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.model.Habit
import com.example.myapplication.databinding.ItemHabitBinding

class HabitsAdapter(
    private var items: List<Habit> = emptyList()
) : RecyclerView.Adapter<HabitsAdapter.HabitViewHolder>() {

    inner class HabitViewHolder(
        private val binding: ItemHabitBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(habit: Habit) {
            binding.tvHabitName.text = habit.title
            binding.tvHabitType.text = habit.category

            // 🎨 Цвет фона в зависимости от категории
            val bgColor = when (habit.category) {
                "Регулярна" -> ContextCompat.getColor(binding.root.context, R.color.purpleHabit)
                "Шкідлива" -> ContextCompat.getColor(binding.root.context, R.color.redHabit)
                "Одноразова" -> ContextCompat.getColor(binding.root.context, R.color.blueHabit)
                else -> Color.parseColor("#2C2F33") // стандартный тёмный
            }

            binding.itemContainer.setBackgroundColor(bgColor)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newList: List<Habit>) {
        items = newList
        notifyDataSetChanged()
    }
}
