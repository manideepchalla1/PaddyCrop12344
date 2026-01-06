package com.example.paddycrop.screens

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.paddycrop.R
import com.example.paddycrop.databinding.ItemSavedScanBinding

class SavedScansAdapter(
    private val onItemClick: (SavedScanUiModel) -> Unit
) : ListAdapter<SavedScanUiModel, SavedScansAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSavedScanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(
        private val binding: ItemSavedScanBinding,
        private val onItemClick: (SavedScanUiModel) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SavedScanUiModel) {
            binding.ivScanThumb.setImageResource(item.thumbnailResId)
            binding.tvScanTitle.text = item.diseaseName
            binding.tvScanDate.text = item.dateText

            if (item.riskLabel.isNullOrBlank()) {
                binding.tvRiskChip.visibility = View.GONE
            } else {
                binding.tvRiskChip.visibility = View.VISIBLE
                binding.tvRiskChip.text = item.riskLabel

                val isMedium = item.riskLabel!!.contains("medium", ignoreCase = true)
                binding.tvRiskChip.setBackgroundResource(
                    if (isMedium) R.drawable.bg_chip_risk_medium else R.drawable.bg_chip_risk_high
                )
                binding.tvRiskChip.setTextColor(
                    binding.root.context.getColor(
                        if (isMedium) R.color.risk_medium_text else R.color.risk_high_text
                    )
                )
            }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<SavedScanUiModel>() {
        override fun areItemsTheSame(oldItem: SavedScanUiModel, newItem: SavedScanUiModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: SavedScanUiModel, newItem: SavedScanUiModel): Boolean {
            return oldItem == newItem
        }
    }
}
