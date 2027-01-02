package com.example.multilists.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.example.multilists.ListDetails
import com.example.multilists.MainViewModel
import com.example.multilists.R
import com.example.multilists.database.SingleList
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ListsScreen(mainVM: MainViewModel = koinViewModel(), navBackStack: NavBackStack<NavKey>,
                innerPadding: PaddingValues) {
    val isDialogShown = remember { mutableStateOf(false) }
    var listTitle = rememberTextFieldState("")
    var listDescription = rememberTextFieldState("")
    var btPadding = 10.dp
    val lists = mainVM.lists.collectAsStateWithLifecycle()

    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = {
            isDialogShown.value = !isDialogShown.value
        }) {
            Icon(painter = painterResource(R.drawable.add_sym),
                contentDescription = "")
        }
    }, topBar = {
        TopAppBar(title = { Text("Top app bar") })
    }, floatingActionButtonPosition = FabPosition.End) {
        if (isDialogShown.value == true) {
            BasicAlertDialog(onDismissRequest = {
                isDialogShown.value = false
            }, Modifier) {
                Surface(
                    modifier = Modifier.wrapContentWidth().wrapContentHeight(),
                    shape = MaterialTheme.shapes.large,
                    tonalElevation = AlertDialogDefaults.TonalElevation,
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text =
                                "Create a new list.",
                            modifier = Modifier.padding(btPadding)
                         )
                        OutlinedTextField(state = listTitle,
                            placeholder =  {
                                Text("Title of the new list.")
                            }, modifier = Modifier.padding(btPadding))
                        OutlinedTextField(state = listDescription,
                            placeholder =  {
                                Text("Enter a description.")
                            }, modifier = Modifier.padding(btPadding))
                        Row(modifier = Modifier.fillMaxWidth().padding(btPadding),
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(onClick = {
                                val newSingleList = SingleList(
                                    title = (listTitle.text as String).trim(),
                                    description = (listDescription.text as String).trim())
                                mainVM.insertNewList(newSingleList)

                                isDialogShown.value = false
                                listTitle.clearText()
                                listDescription.clearText()
                            }, enabled = listTitle.text.length >= 2) {
                                Text("Submit")
                            }
                            Button(onClick = {
                                isDialogShown.value = false
                            }) {
                                Text("Cancel")
                            }
                        }
                    }
                }
            }
        }
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            LazyColumn() {
                items(items = lists.value) {
                    Card(modifier = Modifier.fillMaxSize()
                        .padding(horizontal = 10.dp)
                        .padding(vertical = 8.dp).clickable() {
                            navBackStack.add(ListDetails)
                        }) {
                        Column(modifier = Modifier
                            .padding(12.dp)) {
                            Text(it.title, fontWeight = FontWeight.Bold)
                            Text(it.description)
                        }
                    }
                }
            }
        }
    }
}

