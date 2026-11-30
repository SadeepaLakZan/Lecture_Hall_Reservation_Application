package com.example.lecturehallreservationapplication.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lecturehallreservationapplication.R
import com.example.lecturehallreservationapplication.ui.theme.BrandNavy
import com.example.lecturehallreservationapplication.ui.theme.BrandOrange

@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    showText: Boolean = true,
    navyColor: Color = BrandNavy,
    orangeColor: Color = BrandOrange
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // High Quality Vector Graphic of the Logo
        Image(
            painter = painterResource(id = R.drawable.ic_lecture_hall_logo),
            contentDescription = "Lecture Hall Reservation Logo",
            modifier = Modifier.size(160.dp)
        )

        if (showText) {
            Spacer(modifier = Modifier.height(4.dp))

            // Text "Lecture Hall"
            Text(
                text = "Lecture Hall",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = navyColor,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Text "- Reservation -"
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(2.5.dp)
                        .background(navyColor)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Reservation",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = orangeColor,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(2.5.dp)
                        .background(navyColor)
                )
            }
        }
    }
}
