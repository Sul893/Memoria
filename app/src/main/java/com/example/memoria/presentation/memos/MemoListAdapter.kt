package com.example.memoria.presentation.memos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.memoria.databinding.MemoFragmentBinding
import com.example.memoria.domain.MemoEntity

class MemoListAdapter(
    private var memoList: List<MemoEntity> = emptyList()
): RecyclerView.Adapter<MemoListAdapter.MemoListViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MemoListViewHolder {
        val binding = MemoFragmentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MemoListViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MemoListViewHolder,
        position: Int
    ){
        val memo = memoList[position]
        holder.binding.tvName.text = memo.name
        holder.binding.tvStatus.text = memo.status.toString()
    }

    override fun getItemCount(): Int {
        return memoList.size
    }

    fun submitList(memos: List<MemoEntity>) {
        memoList = memos
        notifyDataSetChanged()
    }


    class MemoListViewHolder(
        val binding: MemoFragmentBinding
    ): RecyclerView.ViewHolder(binding.root)
}
