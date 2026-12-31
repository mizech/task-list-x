package com.example.multilists.di

import androidx.appcompat.widget.AppCompatDrawableManager.get
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.multilists.MainViewModel
import com.example.multilists.database.AppDatabase
import com.example.multilists.database.DatabaseInstance
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.koin.plugin.module.dsl.viewModel

val appModule = module {
    single<AppDatabase> {
        DatabaseInstance.getAppDatabase(androidContext())
    }

    viewModel { MainViewModel(
        context = androidContext()
    ) }
}