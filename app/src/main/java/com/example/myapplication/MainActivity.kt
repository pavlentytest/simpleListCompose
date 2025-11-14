@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            MyApplicationTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            navigationIcon = { Icon(Icons.Default.Home, "")  },
                            actions = {
                                IconButton ({}) { Icon(Icons.Default.Home, "") }

                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            ),
                            title = {
                                Text("Small Top App Bar")
                            }
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = { /* do something */ },
                            containerColor = BottomAppBarDefaults.bottomAppBarFabColor,
                            elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation()
                        ) {
                            Icon(Icons.Filled.Add, "Localized description")
                        }
                    },
                    bottomBar = {
                        BottomAppBar(
                            actions = {
                                IconButton(onClick = { /* do something */ }) {
                                    Icon(
                                        Icons.Filled.Check,
                                        contentDescription = "Localized description"
                                    )
                                }
                                IconButton(onClick = { /* do something */ }) {
                                    Icon(
                                        Icons.Filled.Edit,
                                        contentDescription = "Localized description",
                                    )
                                }
                                IconButton(onClick = { /* do something */ }) {
                                    Icon(
                                        Icons.Filled.Check,
                                        contentDescription = "Localized description",
                                    )
                                }
                                IconButton(onClick = { /* do something */ }) {
                                    Icon(
                                        Icons.Filled.AccountBox,
                                        contentDescription = "Localized description",
                                    )
                                }
                            })
                    },
                )
                { paddingValues ->
                    ShowText(Modifier.padding(paddingValues))
                }
            }
        }
    }
}

@Composable
fun ShowText(modifier: Modifier = Modifier) {
    var counter by rememberSaveable { mutableStateOf(0) }
    Column(modifier = modifier
        .background(colorResource(R.color.teal_200))
        .fillMaxWidth()) {
        Text(
            modifier = Modifier.padding(top = dimensionResource(R.dimen.first1)),
            text = counter.toString(),
            fontSize = 100.sp,
            color = colorResource(R.color.purple_200)
        )
        Button(onClick = { counter++ }) {
            Text(text=stringResource(R.string.press_on_me))
        }
    }
}
data class Student(val name: String, val age: Int)
@Preview(showSystemUi = true)
@Composable
fun PreviewShowText() {
    val students = listOf(Student("Ivan",20),
        Student("Olga",19),
        Student("Maria",18),
        Student("Peter", 21),
                Student("Ivan",20),
    Student("Olga",19),
    Student("Maria",18),
    Student("Peter", 21),
    Student("Ivan",20),
    Student("Olga",19),
    Student("Maria",18),
    Student("Peter", 21)
    )
    Column(modifier = Modifier.padding(vertical = 50.dp)){
        for(s in students){
            Row(modifier = Modifier.padding(10.dp).fillMaxWidth()){
                Box(modifier=Modifier.size(50.dp).background(Color.Cyan)) {
                    Text(s.age.toString())
                }
                Text(text = s.name, fontSize = 28.sp, modifier = Modifier.padding(10.dp))
            }
        }
    }
    // RecyclerView -> list (adapter,.....)



}

