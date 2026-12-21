package com.soft.jetpackcompose.jetpack_compose.basics.imageextras

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.soft.jetpackcompose.R

// clip() changes the shape of an image; border, shadow, alpha and colorFilter change how it looks.
@Preview(showBackground = true)
@Composable
fun ImageShapeExample() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Label("Circle, rounded and cut-corner")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Pic(R.drawable.img_flower, Modifier.clip(CircleShape))
            Pic(R.drawable.img_flower, Modifier.clip(RoundedCornerShape(24.dp)))
            Pic(R.drawable.img_flower, Modifier.clip(CutCornerShape(20.dp)))
        }

        Label("Circle with border (profile picture style)")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Pic(
                R.drawable.img_profile,
                Modifier
                    .clip(CircleShape)
                    .border(3.dp, MaterialTheme.colorScheme.primary, CircleShape)
            )
            Pic(
                R.drawable.img_profile,
                Modifier
                    .clip(CircleShape)
                    .border(6.dp, Color(0xFFFFB300), CircleShape)
            )
        }

        Label("Shadow")
        Pic(
            R.drawable.img_beach,
            Modifier
                .shadow(12.dp, RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp)),
            width = 220
        )

        Label("Alpha (transparency): 1.0, 0.6, 0.3")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Pic(R.drawable.img_sunset, Modifier.clip(RoundedCornerShape(12.dp)).alpha(1f))
            Pic(R.drawable.img_sunset, Modifier.clip(RoundedCornerShape(12.dp)).alpha(0.6f))
            Pic(R.drawable.img_sunset, Modifier.clip(RoundedCornerShape(12.dp)).alpha(0.3f))
        }

        Label("ColorFilter: original, black & white, tinted")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Pic(R.drawable.img_forest, Modifier.clip(RoundedCornerShape(12.dp)))
            Pic(
                R.drawable.img_forest,
                Modifier.clip(RoundedCornerShape(12.dp)),
                filter = ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
            )
            Pic(
                R.drawable.img_forest,
                Modifier.clip(RoundedCornerShape(12.dp)),
                filter = ColorFilter.tint(Color(0x88E53935), androidx.compose.ui.graphics.BlendMode.SrcAtop)
            )
        }
    }
}

@Composable
private fun Label(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
}

@Composable
private fun Pic(res: Int, modifier: Modifier, filter: ColorFilter? = null, width: Int = 90) {
    Image(
        painter = painterResource(res),
        contentDescription = null,
        modifier = modifier.size(width.dp, (width * if (width > 100) 0.65 else 1.0).dp),
        contentScale = ContentScale.Crop,
        colorFilter = filter
    )
}
