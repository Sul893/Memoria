package com.example.memoria.presentation.creation

import androidx.lifecycle.ViewModel

class CreationViewModel: ViewModel() {

    private var name: String = ""

    fun setName(name: String){
        this.name = name
    }
}