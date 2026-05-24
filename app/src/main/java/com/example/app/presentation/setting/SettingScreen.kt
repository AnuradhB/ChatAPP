package com.sayhio.app.presentation.setting

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sayhio.app.presentation.CommonTopBar
import com.sayhio.app.ui.theme.TODAYTheme

@Composable
fun SettingScreen(
    onBack: () -> Unit,
    onSuccess: (String) -> Unit
) {

    Scaffold(
        topBar = {
            CommonTopBar(
                title = "Settings",
                showBack = true,
                onBackClick = { onBack() }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {

            SettingItem(
                title = "Profile",
                onClick = { onSuccess("profile") }
            )

            SettingItem(
                title = "Theme",
                onClick = { onSuccess("theme") }
            )

            SettingItem(

                title = "Logout",
                onClick = { onSuccess("logout") }
            )
        }
    }
}


@Composable
fun SettingItem(
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(16.dp),
        onClick = onClick
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 🔹 Title
            Text(
                text = title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )

            // 🔹 Arrow Icon
//            Icon(
//                imageVector = Icons.Default.ArrowForwardIos,
//                contentDescription = null,
//                tint = Color.Gray
//            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SettingPreview() {
    TODAYTheme {
        SettingScreen(onBack = {}, onSuccess = {

        })
    }
}