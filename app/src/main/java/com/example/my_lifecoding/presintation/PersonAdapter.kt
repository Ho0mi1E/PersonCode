package com.example.my_lifecoding.presintation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.my_lifecoding.databinding.ItemInfoBinding
import com.example.my_lifecoding.domain.model.Person

class PersonAdapter : ListAdapter<Person, PersonViewHolder>(PersonDiffCallBack()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonViewHolder {
        val viewBinding = ItemInfoBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return PersonViewHolder(viewBinding)
    }

    override fun onBindViewHolder(
        holder: PersonViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    class PersonDiffCallBack : DiffUtil.ItemCallback<Person>(){
        override fun areItemsTheSame(
            oldItem: Person,
            newItem: Person
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Person,
            newItem: Person
        ): Boolean {
            return oldItem == newItem
        }
    }
}