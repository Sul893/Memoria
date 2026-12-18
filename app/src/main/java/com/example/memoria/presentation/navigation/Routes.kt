package com.example.memoria.presentation.navigation

import com.example.memoria.presentation.creation.CreationViewModel
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data object Create
@Serializable
data object CreateMemo{}

@Serializable
data object CreateTask{}

@Serializable
data object CreateSchedule{}