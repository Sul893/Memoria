package com.example.memoria.presentation.creation

import androidx.lifecycle.ViewModel
import com.example.memoria.domain.Repository.MemoRepository

class CreationViewModel(
    memoRepository: MemoRepository
): ViewModel() {


    private var name: String = ""

    fun setName(name: String){
        this.name = name
    }

}