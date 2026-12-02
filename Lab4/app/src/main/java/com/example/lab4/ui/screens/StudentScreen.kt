package com.example.lab4.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lab4.AppViewModel

@Composable
fun StudentScreen(
    appViewModel: AppViewModel,
    modifier: Modifier = Modifier
) {
    val studentInfo by appViewModel.studentInfo.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = studentInfo,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Button(
            onClick = {
                appViewModel.updateStudentInfo("Лабораторну роботу №4 виконано!")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Показати статус", fontSize = 14.sp)
        }
    }
}
