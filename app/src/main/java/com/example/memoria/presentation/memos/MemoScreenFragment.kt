package com.example.memoria.presentation.memos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.memoria.databinding.MemoScreenFragmentBinding
import com.example.memoria.presentation.main.MainScreenViewModel
import kotlinx.coroutines.launch

class MemoScreenFragment: Fragment(){

    private var _binding: MemoScreenFragmentBinding? = null
    val binding get() = _binding!!

    private val viewModel: MainScreenViewModel by activityViewModels()
    private val adapter = MemoListAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = MemoScreenFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvMemoList.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMemoList.adapter = adapter

    }

    override fun onDestroyView() {
        binding.rvMemoList.adapter = null
        _binding = null
        super.onDestroyView()
    }

}
