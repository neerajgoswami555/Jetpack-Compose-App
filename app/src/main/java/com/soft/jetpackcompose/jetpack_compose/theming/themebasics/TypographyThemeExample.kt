package com.soft.jetpackcompose.jetpack_compose.theming.themebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Typography = the set of text styles of the theme (displayLarge ... labelSmall).
// Change them in ONE place and every Text that uses MaterialTheme.typography follows.
// To use your own font file: put it in res/font and build FontFamily(Font(R.font.my_font)).
private fun Typography.withFamily(family: FontFamily) = copy(
    displayMedium = displayMedium.copy(fontFamily = family),
    headlineMedium = headlineMedium.copy(fontFamily = family),
    titleLarge = titleLarge.copy(fontFamily = family),
    titleMedium = titleMedium.copy(fontFamily = family),
    bodyLarge = bodyLarge.copy(fontFamily = family),
    bodyMedium = bodyMedium.copy(fontFamily = family),
    labelLarge = labelLarge.copy(fontFamily = family)
)

@Preview(showBackground = true)
@Composable
fun TypographyThemeExample() {
    val options = listOf("Default" to FontFamily.Default, "Serif" to FontFamily.Serif, "Monospace" to FontFamily.Monospace, "Cursive" to FontFamily.Cursive)
    var selected by remember { mutableStateOf(0) }
    var big by remember { mutableStateOf(false) }

    var typography = MaterialTheme.typography.withFamily(options[selected].second)
    if (big) {
        // scale a few styles up, like an "accessibility" setting
        typography = typography.copy(
            bodyLarge = typography.bodyLarge.copy(fontSize = 22.sp, lineHeight = 30.sp),
            bodyMedium = typography.bodyMedium.copy(fontSize = 20.sp, lineHeight = 28.sp)
        )
    }

    MaterialTheme(typography = typography) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                options.forEachIndexed { i, (name, _) ->
                    FilterChip(selected = selected == i, onClick = { selected = i }, label = { Text(name) })
                }
            }
            FilterChip(selected = big, onClick = { big = !big }, label = { Text("Larger body text") })

            Text("Display", style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold)
            Text("Headline", style = MaterialTheme.typography.headlineMedium)
            Text("Title large", style = MaterialTheme.typography.titleLarge)
            Text("Title medium", style = MaterialTheme.typography.titleMedium)
            Text(
                "Body large: Compose makes UI code short and readable because the screen is just a function of its state.",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                "Body medium: the second paragraph style, used for most normal text in an app.",
                style = MaterialTheme.typography.bodyMedium
            )
            Text("LABEL LARGE", style = MaterialTheme.typography.labelLarge)
        }
    }
}
