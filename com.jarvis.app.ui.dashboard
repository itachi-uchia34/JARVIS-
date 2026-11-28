package com.jarvis.app.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.jarvis.app.ui.face.JarvisFace
import com.jarvis.app.ui.face.JarvisState
import com.jarvis.app.ui.navigation.Section
import com.jarvis.app.ui.theme.JarvisBlack
import com.jarvis.app.ui.theme.JarvisDarkGreen
import com.jarvis.app.ui.theme.JarvisGreen

@Composable
fun JarvisRoot() {
    var selected by rememberSaveable { mutableStateOf(Section.BRAIN.name) }
    var state by rememberSaveable { mutableStateOf(JarvisState.IDLE.name) }
    val selectedSection = Section.valueOf(selected)
    val currentState = JarvisState.valueOf(state)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JarvisBlack)
            .statusBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "J.A.R.V.I.S",
            style = MaterialTheme.typography.headlineMedium,
            color = JarvisGreen,
            fontFamily = FontFamily.Monospace
        )

        JarvisFace(state = currentState)

        StateSelector(
            current = currentState,
            onSelect = { state = it.name }
        )

        SectionGrid(
            selected = selectedSection,
            onSelect = { selected = it.name },
            modifier = Modifier.weight(1f)
        )

        SectionDetail(section = selectedSection)
    }
}

@Composable
private fun StateSelector(current: JarvisState, onSelect: (JarvisState) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        JarvisState.entries.forEach { s ->
            val active = s == current
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp)
                    .border(
                        1.dp,
                        JarvisGreen.copy(alpha = if (active) 1f else 0.3f),
                        RoundedCornerShape(8.dp)
                    )
                    .background(
                        if (active) JarvisDarkGreen else JarvisBlack,
                        RoundedCornerShape(8.dp)
                    )
                    .clickable { onSelect(s) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = s.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = JarvisGreen,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
private fun SectionGrid(
    selected: Section,
    onSelect: (Section) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(Section.entries) { section ->
            val isSelected = section == selected
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .border(
                        1.dp,
                        JarvisGreen.copy(alpha = if (isSelected) 1f else 0.25f),
                        RoundedCornerShape(10.dp)
                    )
                    .background(
                        if (isSelected) JarvisDarkGreen else JarvisBlack,
                        RoundedCornerShape(10.dp)
                    )
                    .clickable { onSelect(section) }
                    .padding(10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = JarvisGreen,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}
