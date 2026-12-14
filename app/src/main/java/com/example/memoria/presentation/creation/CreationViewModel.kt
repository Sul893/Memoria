package com.example.memoria.presentation.creation

import androidx.lifecycle.ViewModel
import com.example.memoria.domain.MemoEntity
import com.example.memoria.domain.Repository.MemoRepository
import kotlinx.serialization.Serializable

@Serializable
class CreationViewModel(
    val memoRepository: MemoRepository
): ViewModel() {


    private var name: String = ""


    fun setName(name: String){
        this.name = name
        memoRepository.addMemo(MemoEntity(name = name))
    }

}