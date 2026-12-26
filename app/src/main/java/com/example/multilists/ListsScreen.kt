package com.example.multilists

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ListsScreen(innerPadding: PaddingValues) {
    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = {
            println("Testing, 1234 ...")
        }) {
            Icon(painter = painterResource(R.drawable.add_sym),
                contentDescription = "")
        }
    }, floatingActionButtonPosition = FabPosition.End) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Text(
                "The Lists-screen ...",
                fontSize = 28.sp,
                color = Color.Green,
                fontWeight = FontWeight.Bold
            )
        }
    }


}