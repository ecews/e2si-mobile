package org.ecews.e2si.core.presentation.components.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ecews.e2si.R
import org.ecews.e2si.ui.theme.E2SITheme
import org.ecews.e2si.ui.theme.md_theme_light_dashboard1
import org.ecews.e2si.ui.theme.md_theme_light_dashboard2
import org.ecews.e2si.ui.theme.md_theme_light_dashboard3

@Composable
fun AppAnalyticsDashboard (
    dashboardDataOne: DashboardData?,
    dashboardDataTwo: DashboardData?,
    dashboardDataThree: DashboardData?
){
    Column(
        //modifier = Modifier.padding(20.dp)
    ) {
        if (dashboardDataOne !== null){
            Dashboard(dashboardData = dashboardDataOne)
        }

        Row (
            modifier = Modifier
                .padding(top = 10.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (dashboardDataTwo != null) {
                Dashboard(dashboardData = dashboardDataTwo)
            }
            if (dashboardDataThree != null) {
                Dashboard(dashboardData = dashboardDataThree)
            }
        }
    }
}

@Composable
fun Dashboard(dashboardData: DashboardData){
    val modifier: Modifier = Modifier
    Box(
        modifier = modifier
            .then(if (dashboardData.width != null) modifier.width(dashboardData.width) else modifier)
            .fillMaxWidth()
            .height(dashboardData.height)
            .background(
                color = dashboardData.color,
                shape = RoundedCornerShape(10.dp)
            ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.BottomEnd)
        ){
            Image(
                painter = painterResource(id = R.drawable.dash_2_img_1),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .size(width = 45.dp, height = 45.dp)
                    .align(Alignment.BottomEnd)
                    .padding(end = 0.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.dash_2_img_2),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    //.size(width = 30.dp, height = 30.dp)
                    .align(Alignment.BottomEnd)
                    .padding(end = 20.dp)
            )
        }
        if (dashboardData.inlineText){
        Row (
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ){
            Row(
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text=dashboardData.value,
                    color = MaterialTheme.colorScheme.surface,
                    style = TextStyle(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 30.sp
                    )
                )
                Spacer(modifier = Modifier.padding(start = 10.dp))
                Text(
                    text=dashboardData.text,
                    color = MaterialTheme.colorScheme.surface,
                    style = TextStyle(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp
                    ),
                    modifier = Modifier.padding(top = 7.dp)
                )
            }
        }
    } else{
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text=dashboardData.text,
                color = MaterialTheme.colorScheme.surface,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            )
            Spacer(modifier = Modifier.padding(top = 10.dp))
            Text(
                text=dashboardData.value,
                color = MaterialTheme.colorScheme.surface,
                style = TextStyle(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 30.sp
                )
            )
        }
    }
    }
}

data class DashboardData (
    val text: String,
    val value: String,
    val color: Color,
    val width: Dp?,
    val height: Dp,
    val inlineText: Boolean
)

@Preview
@Composable
private fun PreviewAppAnalyticsDashboard() {
    E2SITheme {
        val dashboardDataOne = DashboardData(text = "Scheduled Consultations", value = "500",
            color = md_theme_light_dashboard3, width = null, height = 80.dp, inlineText = true)
        val dashboardDataTwo = DashboardData(text = "Total Patients", value = "1,579",
            color = md_theme_light_dashboard1, width = 170.dp, height = 100.dp, inlineText = false)
        val dashboardDataThree = DashboardData(text = "Pending", value = "105",
            color = md_theme_light_dashboard2, width = 170.dp, height = 100.dp, inlineText = false)
        AppAnalyticsDashboard(dashboardDataOne, dashboardDataTwo, dashboardDataThree)
    }
}
