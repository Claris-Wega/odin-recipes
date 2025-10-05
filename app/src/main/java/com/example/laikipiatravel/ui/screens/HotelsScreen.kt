package com.example.laikipiatravel.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laikipiatravel.data.SeedData

@Composable
fun HotelsScreen(contentPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(contentPadding)
            .padding(12.dp)
    ) {
        Text("Stay in Laikipia", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(8.dp))
        SeedData.hotels.forEach { hotel ->
            val subtitle = buildString {
                if (!hotel.priceHint.isNullOrBlank()) append("Price: ${hotel.priceHint}\n")
                append(hotel.description)
            }
            CardWithImage(
                title = hotel.name,
                description = subtitle,
                imageUrl = hotel.imageUrl
            )
            Spacer(Modifier.height(12.dp))
        }
        Spacer(Modifier.height(24.dp))
    }
}
