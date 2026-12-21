package com.soft.jetpackcompose.jetpack_compose.theming.themebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Never hard-code colours in screens. Ask the theme: MaterialTheme.colorScheme.<role>.
// Each "on" colour is the colour to use for text and icons placed ON the matching background.
// These swatches show the roles of the theme this app is using right now (try dark mode on your phone).
@Preview(showBackground = true)
@Composable
fun ColorRolesExample() {
    val c = MaterialTheme.colorScheme
    val roles = listOf(
        Triple("primary / onPrimary", c.primary, c.onPrimary),
        Triple("primaryContainer / onPrimaryContainer", c.primaryContainer, c.onPrimaryContainer),
        Triple("secondary / onSecondary", c.secondary, c.onSecondary),
        Triple("secondaryContainer / onSecondaryContainer", c.secondaryContainer, c.onSecondaryContainer),
        Triple("tertiary / onTertiary", c.tertiary, c.onTertiary),
        Triple("tertiaryContainer / onTertiaryContainer", c.tertiaryContainer, c.onTertiaryContainer),
        Triple("surface / onSurface", c.surface, c.onSurface),
        Triple("surfaceVariant / onSurfaceVariant", c.surfaceVariant, c.onSurfaceVariant),
        Triple("background / onBackground", c.background, c.onBackground),
        Triple("error / onError", c.error, c.onError),
        Triple("errorContainer / onErrorContainer", c.errorContainer, c.onErrorContainer),
        Triple("inverseSurface / inverseOnSurface", c.inverseSurface, c.inverseOnSurface)
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        roles.forEach { (name, background, onBackground) -> Swatch(name, background, onBackground) }
        Text("outline (borders and dividers)", color = c.outline, modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
private fun Swatch(name: String, background: Color, onBackground: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(background)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(name, color = onBackground)
    }
}
