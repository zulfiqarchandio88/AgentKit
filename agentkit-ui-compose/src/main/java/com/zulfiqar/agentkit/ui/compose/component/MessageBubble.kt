package com.zulfiqar.agentkit.ui.compose.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MessageBubble(
    text: String
) {
    Surface {
        Text(
            text = text,
            modifier = Modifier.padding(12.dp)
        )
    }
}