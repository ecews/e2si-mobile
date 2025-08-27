package org.ecews.e2si.core.presentation.components.composables

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.ui.theme.E2SITheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E2SIAppBar (
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    appBarText: String?,
){
    val modifier = Modifier
    if (navigationIcon != null) {
        TopAppBar(
            title = {
                if (appBarText !== null){
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        contentAlignment = Alignment.Center
                    ){
                        Text(modifier = Modifier.padding(start = 0.dp),
                            text = appBarText,
                            textAlign = TextAlign.Start,
                            style = TextStyle(
                                fontWeight = FontWeight.ExtraBold
                            ),
                        )
                    }
                }
            },
            navigationIcon = navigationIcon,
            actions = actions
        )
    }
}

@Composable
fun AppCircularIcon(
    onClick: () -> Unit,
    icon: ImageVector
){
    Surface(
        shape = CircleShape,
        shadowElevation = 3.dp,
        modifier = Modifier
            .padding(top = 10.dp)
            .size(40.dp) // Set the size of the circle
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = CircleShape
            ),
        onClick = onClick
    ) {
        Icon(
            modifier = Modifier
                .size(15.dp)
                .padding(10.dp),
            imageVector = icon,
            contentDescription = ""
        )
    }
}

@Preview
@Composable
private fun PreviewE2SIAppBar() {
    E2SITheme {
        E2SIAppBar(
            appBarText = "Patient Details",
            actions = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    Surface(
                        shape = CircleShape,
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .size(40.dp) // Set the size of the circle
                            .background(
                                color = MaterialTheme.colorScheme.surface,
                                shape = CircleShape
                            ),
                        onClick = {}
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(15.dp)
                                .padding(10.dp),
                            imageVector = Icons.Default.Search,
                            contentDescription = ""
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .size(40.dp) // Set the size of the circle
                            .background(
                                color = MaterialTheme.colorScheme.surface,
                                shape = CircleShape
                            ),
                        onClick = {}
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(15.dp)
                                .padding(10.dp),
                            imageVector = Icons.Default.NotificationsNone,
                            contentDescription = ""
                        )
                    }
                }
            }
        )
    }
}