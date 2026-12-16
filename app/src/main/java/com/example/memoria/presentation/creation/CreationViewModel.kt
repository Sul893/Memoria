package com.example.memoria.presentation.creation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.memoria.domain.MemoEntity
import com.example.memoria.domain.Repository.MemoRepository
import com.example.memoria.presentation.MemoriaApplication
import kotlinx.serialization.Serializable


class CreationViewModel(
    val memoRepository: MemoRepository
): ViewModel() {


    private var name: String = ""


    fun setName(name: String){
        this.name = name
        memoRepository.addMemo(MemoEntity(name = name))
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory{
            initializer {
                val memoRepository = (this[APPLICATION_KEY] as MemoriaApplication).memoRepository
                CreationViewModel(
                    memoRepository
                )
            }
        }
    }
}