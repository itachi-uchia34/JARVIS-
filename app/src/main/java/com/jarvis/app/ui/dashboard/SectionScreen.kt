package com.jarvis.app.ui.dashboard

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.jarvis.app.ui.navigation.Section
import com.jarvis.app.ui.theme.JarvisGreen
import com.jarvis.app.ui.theme.JarvisTextMuted

@Composable
fun SectionDetail(section: Section, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, JarvisGreen.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = section.title.uppercase(),
            style = MaterialTheme.typography.titleMedium,
            color = JarvisGreen,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = section.description,
            style = MaterialTheme.typography.bodySmall,
            color = JarvisTextMuted
        )
        Text(
            text = "STATUS: NOT IMPLEMENTED YET. SCHEDULED FOR ${section.phase.uppercase()}.",
            style = MaterialTheme.typography.labelSmall,
            color = JarvisTextMuted,
            fontFamily = FontFamily.Monospace
        )
    }
}
