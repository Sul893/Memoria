package com.example.memoria.presentation.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavGraph
import androidx.navigation.createGraph
import androidx.navigation.findNavController
import androidx.navigation.fragment.fragment
import com.example.memoria.R
import com.example.memoria.databinding.MainScreenBinding
import com.example.memoria.presentation.creation.CreateScreen
import com.example.memoria.presentation.creation.CreationViewModel
import com.example.memoria.presentation.memos.MemoScreenFragment
import com.example.memoria.presentation.navigation.Create
import com.example.memoria.presentation.navigation.Home
import kotlinx.serialization.Serializable

class MainScreen(
    val creationVm: CreationViewModel
) : AppCompatActivity() {

    private lateinit var binding: MainScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = MainScreenBinding.inflate(layoutInflater)
        val view = binding.root

        val navController = findNavController(R.id.fcv_navHostFragment)

        navController.graph = navController.createGraph(
            startDestination = Home(creationVm)
        ){
            fragment<HomeFragment, Home>()
            fragment<CreateScreen, Create>()
        }

        setContentView(view)
    }
}
