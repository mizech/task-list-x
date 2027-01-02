package com.example.multilists

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multilists.database.AppDatabase
import com.example.multilists.database.DatabaseInstance
import com.example.multilists.database.SingleList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.mutableListOf

class MainViewModel(val context: Context): ViewModel() {
    private val appDB = DatabaseInstance.getAppDatabase(context)
    private var lidActiveList: Int? = 0

    private val _lists
        = MutableStateFlow<List<SingleList>>(emptyList())
    val lists = _lists.asStateFlow()

    init {
        loadLists()
    }

    fun loadLists() {
        viewModelScope.launch {
            _lists.value = appDB.singleListDao().getAllLists()
        }
    }

    fun insertNewList(newSingleList: SingleList) {
        viewModelScope.launch {
            appDB.singleListDao().insert(newSingleList)
            loadLists()
        }
    }
}

