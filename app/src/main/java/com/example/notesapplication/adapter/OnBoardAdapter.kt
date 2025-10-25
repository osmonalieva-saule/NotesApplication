package com.example.notesapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapplication.data.models.OnBoardModel
import com.example.notesapplication.databinding.ItemOnBoardBinding

class OnBoardAdapter(
    private val onBoardList: List<OnBoardModel>,
    private val onStart: () -> Unit
) : RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {

    inner class OnBoardViewHolder(private val binding: ItemOnBoardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun onBind(onBoard: OnBoardModel) {
            binding.tvTitle.text = onBoard.title
            binding.tvDesc.text = onBoard.desc
            binding.lottieAnim.setAnimation(onBoard.animRes)
            binding.lottieAnim.playAnimation()

            if (bindingAdapterPosition == onBoardList.size - 1) {
                binding.tvSkip.visibility = View.INVISIBLE
                binding.btnStart.visibility = View.VISIBLE
                binding.btnStart.setOnClickListener {
                    onStart()
                }
            } else {
                binding.btnStart.visibility = View.INVISIBLE
                binding.tvSkip.visibility = View.VISIBLE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnBoardViewHolder {
        return OnBoardViewHolder(
            ItemOnBoardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun getItemCount(): Int = onBoardList.size

    override fun onBindViewHolder(holder: OnBoardViewHolder, position: Int) {
        holder.onBind(onBoardList[position])
    }
}