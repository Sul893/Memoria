package com.example.memoria.domain

import java.sql.Timestamp

data class MemoEntity(
    val id: Long = 0,
    val projectId: Long = 0,
    val name: String,
    val description: String = "",
    val status: MemoStatus = MemoStatus.ACTIVE,
    val startedAt: Timestamp? = null,
    val duration: Timestamp? = null ,
    val importance: MemoImportance = MemoImportance.DEFAULT
)

enum class MemoStatus{
    ACTIVE,
    CLOSING,
    OVERDUE,
}

enum class MemoImportance{
    DEFAULT,
    MEDIUM,
    IMPORTANT,
}