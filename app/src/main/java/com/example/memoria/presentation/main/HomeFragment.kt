package com.example.memoria.presentation.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.memoria.databinding.HomeFragmentBinding
import com.example.memoria.domain.Repository.MemoRepository
import com.example.memoria.presentation.creation.CreationViewModel
import com.example.memoria.presentation.navigation.Create

class HomeFragment: Fragment() {

    private val creationVM: CreationViewModel by viewModels()

    private lateinit var binding: HomeFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = HomeFragmentBinding.inflate(layoutInflater)
        val view = binding.root

        binding.nbAdd.setOnClickListener {
            findNavController().navigate(Create)
        }

        return view
    }

}