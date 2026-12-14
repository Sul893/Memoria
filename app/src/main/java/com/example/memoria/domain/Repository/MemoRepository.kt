package com.example.memoria.domain.Repository

import com.example.memoria.domain.MemoEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.serialization.Serializable


@Serializable
class MemoRepository {
    private val memoList = ArrayList<MemoEntity>()

    fun addMemo(memo: MemoEntity){
        memoList.add(memo)
    }
}