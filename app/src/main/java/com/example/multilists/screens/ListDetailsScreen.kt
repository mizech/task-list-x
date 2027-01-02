package com.example.multilists.screens

import android.annotation.SuppressLint
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.example.multilists.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ListDetailsScreen(navBackStack: NavBackStack<NavKey>) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Top app bar") },
            navigationIcon = {
                IconButton(onClick = {
                    navBackStack.removeAt(navBackStack.lastIndex)
                }) {
                    Icon(painter = painterResource(R.drawable.arrow_back),
                        contentDescription = "")
                }
            })
    }) {

    }
}