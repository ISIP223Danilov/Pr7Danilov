package com.example.passwordmanager.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.passwordmanager.data.PasswordEntry
import com.example.passwordmanager.databinding.ItemEntryBinding

class PasswordAdapter(
    private val onCopy: (PasswordEntry) -> Unit,
    private val onOpen: (PasswordEntry) -> Unit,
    private val onDelete: (PasswordEntry) -> Unit
) : RecyclerView.Adapter<PasswordAdapter.VH>() {

    private var items: List<PasswordEntry> = emptyList()

    fun submitList(list: List<PasswordEntry>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemEntryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class VH(private val binding: ItemEntryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(entry: PasswordEntry) {
            binding.tvSite.text = entry.site
            binding.tvLogin.text = entry.login
            binding.tvPassword.text = "••••••"
            binding.btnCopy.setOnClickListener { onCopy(entry) }
            binding.btnOpen.setOnClickListener { onOpen(entry) }
            binding.btnDelete.setOnClickListener { onDelete(entry) }
        }
    }
}