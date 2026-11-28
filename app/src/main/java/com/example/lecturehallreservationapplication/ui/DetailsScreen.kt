package com.example.lecturehallreservationapplication.ui

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lecturehallreservationapplication.data.AppDatabase
import com.example.lecturehallreservationapplication.data.ScheduleEntity
import com.example.lecturehallreservationapplication.viewmodel.AppViewModel
import kotlinx.coroutines.launch

@Composable
fun DetailsScreen(
    scheduleId: Int,
    viewModel: AppViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var schedule by remember { mutableStateOf<ScheduleEntity?>(null) }

    LaunchedEffect(scheduleId) {
        val db = AppDatabase.getDatabase(context)
        schedule = db.scheduleDao().getScheduleById(scheduleId)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = "Reservation Details",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(20.dp))

            if (schedule == null) {
                CircularProgressIndicator()
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = schedule!!.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = "Hall / Lab: ${schedule!!.hallName}", fontSize = 16.sp)
                        Text(text = "Date: ${schedule!!.date}", fontSize = 16.sp)
                        Text(text = "Time: ${schedule!!.time}", fontSize = 16.sp)
                        Text(text = "Department: ${schedule!!.department}", fontSize = 16.sp)
                        Text(text = "Status: ${schedule!!.status}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(text = "Booked By: ${schedule!!.bookedBy}", fontSize = 14.sp)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        viewModel.toggleScheduleStatus(schedule!!.id, schedule!!.status)
                        coroutineScope.launch {
                            val db = AppDatabase.getDatabase(context)
                            schedule = db.scheduleDao().getScheduleById(scheduleId)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (schedule!!.status == "Confirmed") "Cancel Reservation" else "Re-confirm Reservation")
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_INSERT).apply {
                            data = android.provider.CalendarContract.Events.CONTENT_URI
                            putExtra(android.provider.CalendarContract.Events.TITLE, schedule!!.title)
                            putExtra(android.provider.CalendarContract.Events.EVENT_LOCATION, schedule!!.hallName)
                            putExtra(android.provider.CalendarContract.Events.DESCRIPTION, "Lab & Lecture Hall Reservation for ${schedule!!.department}")
                        }
                        try {
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            // ignore if no calendar app
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add to Phone Calendar")
                }
                Spacer(modifier = Modifier.height(12.dp))
                TextButton(
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Back")
                }
            }
        }
    }
}
