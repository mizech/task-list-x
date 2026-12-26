package com.example.multilists

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

// https://www.youtube.com/watch?v=AgGE3q9ZtrA&t=11s
@Composable
fun MainScreen(mainVM: MainViewModel = koinViewModel()) {
    var backStack = rememberNavBackStack(Lists)
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val navKeys = listOf(Lists, Active, Trash)

    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = {
        NavigationBar() {
            navItems.forEachIndexed { index, item ->
                NavigationBarItem(selected = index == selectedIndex,
                    onClick = {
                        selectedIndex = index
                        backStack.add(navKeys[index])
                    },
                    icon = {
                        Icon(painter = painterResource(item.icon),
                            contentDescription = "")
                    }, label = {
                        Text(item.title)
                    })
            }
        }
    }) { innerPadding ->
        NavDisplay(backStack = backStack, onBack = {
            backStack.removeLastOrNull()
        }, entryProvider = entryProvider {
            entry<Lists> {
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    ListsScreen(innerPadding = innerPadding)
                }
            }
            entry<Active> {
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    Text("The Active-screen ...", fontSize = 24.sp)
                }
            }
            entry<Trash> {
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    Text("The Trash-screen ...", fontSize = 24.sp)
                }
            }
        })
    }
}
