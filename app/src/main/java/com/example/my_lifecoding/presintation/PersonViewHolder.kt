package com.example.my_lifecoding.presintation

import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.my_lifecoding.databinding.ItemInfoBinding
import com.example.my_lifecoding.domain.model.Person

class PersonViewHolder(
    private val binding: ItemInfoBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(item: Person){
        binding.name.text = item.name
        binding.idNumber.text = item.id
        binding.createAt.text = item.createdAt
        binding.imageViewPhoto.load(item.avatar){
            crossfade(false)
        }
    }

}