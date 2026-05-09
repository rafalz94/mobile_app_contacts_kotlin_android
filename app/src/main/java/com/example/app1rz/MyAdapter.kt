package com.example.app1rz

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.app1rz.databinding.RowBinding

class MyAdapter(private val listNumbers: List<NumbersList>) :
    RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    inner class MyViewHolder(binding: RowBinding) : ViewHolder(binding.root) {
        val name = binding.textViewName
        val number = binding.textViewNumber
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val rowBinding = RowBinding.inflate(inflater, parent, false)
        return MyViewHolder(rowBinding)
    }

    override fun getItemCount(): Int {
        return listNumbers.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = listNumbers[position]
        holder.name.text = currentItem.name
        holder.number.text = currentItem.number
    }
}
