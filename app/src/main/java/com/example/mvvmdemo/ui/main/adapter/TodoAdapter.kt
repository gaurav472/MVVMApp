package com.example.mvvmdemo.ui.main.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvmapp.databinding.ItemTodoBinding
import com.example.mvvmdemo.data.local.database.model.TodoEntity

class TodoAdapter :
    RecyclerView.Adapter<TodoAdapter.ViewHolder>() {

    private val list =
        ArrayList<TodoEntity>()

    fun submitList(
        data: List<TodoEntity>
    ) {

        list.clear()

        list.addAll(data)

        notifyDataSetChanged()
    }

    inner class ViewHolder(
        val binding: ItemTodoBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding =
            ItemTodoBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.binding.tvTodo.text =
            item.todo

        holder.binding.tvStatus.text =
            if (item.completed)
                "Completed"
            else
                "Pending"
    }

    override fun getItemCount() =
        list.size
}