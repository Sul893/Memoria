package com.example.memoria.presentation.creation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.createGraph
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.fragment
import com.example.memoria.databinding.CreateFragmentBinding
import com.example.memoria.presentation.navigation.CreateMemo
import com.example.memoria.presentation.navigation.CreateSchedule
import com.example.memoria.presentation.navigation.CreateTask

class CreateScreen: Fragment() {

    private lateinit var binding: CreateFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = CreateFragmentBinding.inflate(layoutInflater)
        val view = binding.root

        val navController = findNavController()
        navController.graph = navController.createGraph(
            startDestination = CreateMemo
        ){
            fragment<MemoCreateFragment, CreateMemo>()
            fragment<ScheduleCreateFragment, CreateSchedule>()
            fragment<TaskCreateFragment, CreateTask>()
        }

        binding.nbMemo.setOnClickListener {
            navController.navigate(CreateMemo)
        }

        binding.nbTask.setOnClickListener {
            navController.navigate(CreateTask)
        }

        binding.nbSchedule.setOnClickListener {
            navController.navigate(CreateSchedule)
        }


        return view
    }
}