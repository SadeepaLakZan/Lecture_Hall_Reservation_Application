package com.example.lecturehallreservationapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lecturehallreservationapplication.viewmodel.AppViewModel

@Composable
fun CalendarScreen(
    viewModel: AppViewModel,
    onNavigateToDetails: (Int) -> Unit
) {
    val schedules by viewModel.schedules.collectAsState()
    var selectedDate by remember { mutableStateOf("2025-05-10") }
    val dates = listOf("2025-05-10", "2025-05-11", "2025-05-12", "2025-05-13")

    val daySchedules = schedules.filter { it.date == selectedDate }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Calendar View",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                dates.forEach { date ->
                    Button(
                        onClick = { selectedDate = date },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedDate == date) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(date.substring(8), fontSize = 12.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Schedules for $selectedDate", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(daySchedules) { schedule ->
                    ScheduleCard(schedule = schedule, onCheckClick = { onNavigateToDetails(schedule.id) })
                }
            }
        }
    }
}
