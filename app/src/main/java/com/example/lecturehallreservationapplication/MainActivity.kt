package com.example.lecturehallreservationapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lecturehallreservationapplication.ui.AppNavGraph
import com.example.lecturehallreservationapplication.ui.theme.LectureHallTheme
import com.example.lecturehallreservationapplication.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: AppViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsState()
            LectureHallTheme(darkTheme = isDarkMode) {
                AppNavGraph(viewModel = viewModel)
            }
        }
    }
}
