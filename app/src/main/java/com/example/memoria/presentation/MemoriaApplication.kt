package com.example.memoria.presentation

import android.app.Application
import com.example.memoria.domain.Repository.MemoRepository
import com.example.memoria.presentation.creation.CreationViewModel
import com.example.memoria.presentation.main.MainScreen
import com.example.memoria.presentation.memos.MemoViewModel

class MemoriaApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        val repository = MemoRepository()
        val vm = CreationViewModel(repository)
        MainScreen(vm)
    }
}