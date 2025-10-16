package com.example.myapplication.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme

/**
 * Minimal theme wrapper to satisfy imports from MainActivity and @Preview.
 * You can expand colors/typography/shapes later.
 */
@Composable
fun HappyBirthdayTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}

