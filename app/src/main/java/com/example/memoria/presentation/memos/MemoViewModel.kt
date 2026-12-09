package com.example.memoria.presentation.memos

import androidx.lifecycle.ViewModel
import com.example.memoria.domain.MemoEntity

class MemoViewModel: ViewModel() {

    val memoList = ArrayList<MemoEntity>()

}