package com.example.notey.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt

@Composable
fun MyColorPicker(
    selectedColor: Color,
    onColorSelected: (Color) -> Unit
) {

    // Colors List
    val colorsList = listOf(
        Color("#eddcd2".toColorInt()),
        Color("#fff1e6".toColorInt()),
        Color("#fde2e4".toColorInt()),
        Color("#d7e3fc".toColorInt()),
        Color("#c5dedd".toColorInt()),
        Color("#dbe7e4".toColorInt()),
        Color("#f0efeb".toColorInt()),
        Color("#d6e2e9".toColorInt()),
        Color("#bcd4e6".toColorInt())
    )

    LazyRow(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {


        items(colorsList) {
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(color = it)
                    .border(
                        width = if (it == selectedColor) 4.dp else 0.5.dp,
                        color = Color.Black,
                        shape = CircleShape
                    )

                    .clickable { onColorSelected(it) }
            )
        }

    }


}
