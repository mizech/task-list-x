package com.example.multilists

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Lists: NavKey

@Serializable
data object Active: NavKey

@Serializable
data object Trash: NavKey

@Serializable
data object ListDetails: NavKey