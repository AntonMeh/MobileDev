package com.example.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4.ui.screens.CounterScreen
import com.example.lab4.ui.screens.MainScreen
import com.example.lab4.ui.screens.StudentScreen
import com.example.lab4.ui.theme.Lab4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                Lab4App()
            }
        }
    }
}

@Composable
fun Lab4App() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.MAIN) }
    val appViewModel: AppViewModel = viewModel(factory = AppViewModel.Factory)

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            when (currentDestination) {
                AppDestinations.MAIN -> MainScreen(
                    appViewModel = appViewModel,
                    modifier = Modifier.padding(innerPadding)
                )

                AppDestinations.COUNTER -> CounterScreen(
                    appViewModel = appViewModel,
                    modifier = Modifier.padding(innerPadding)
                )

                AppDestinations.STUDENT -> StudentScreen(
                    appViewModel = appViewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    MAIN("Головна", R.drawable.ic_home),
    COUNTER("Лічильник", R.drawable.ic_favorite),
    STUDENT("Студент", R.drawable.ic_account_box),
}
