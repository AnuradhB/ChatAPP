package com.sayhio.app.presentation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sayhio.app.R
import com.sayhio.app.ui.theme.TODAYTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonTopBar(
    title: String,
    showBack: Boolean = false,
    onBackClick: () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White // 👈 your color
        ),
        modifier = Modifier
            .fillMaxWidth()
,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    ) {
        TopAppBar(
            title = {
                Text(text = title, style = MaterialTheme.typography.headlineSmall)
            },
            navigationIcon = {
                if (showBack) {
                    IconButton(onClick = {
                        onBackClick()
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.back_arrow_direction_down_right_left_up_2_svgrepo_com),
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            },
            actions = actions
        )
    }

}


@Preview(showBackground = true)
@Composable
fun SettingCommonTask() {
    TODAYTheme {
        CommonTopBar(title = "", showBack = true, onBackClick = {}, actions = {})
    }
}