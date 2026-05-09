package com.example.app1rz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

// ── Komponent 1: Avatar + imię i nazwisko ─────────────────────────────────────
//
// Wyświetla duże kołowe zdjęcie kontaktu (lub inicjały gdy brak URL),
// imię i nazwisko oraz opcjonalny podtytuł (np. relacja / rola).

@Composable
fun ContactAvatarHeader(
    name: String,
    subtitle: String,
    imageUrl: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar
        Box(
            modifier = Modifier
                .size(174.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            if (imageUrl != null) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                // Inicjały gdy brak zdjęcia
                Text(
                    text = contactInitials(name),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Imię i nazwisko
        Text(
            text = name,
            modifier = Modifier.padding(top = 12.dp),
            fontSize = 30.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Podtytuł (relacja / rola)
        Text(
            text = subtitle,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun contactInitials(name: String): String =
    name.split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercaseChar().toString() }

// ── Komponent 2: Wiersz klucz-wartość ────────────────────────────────────────
//
// Wyświetla parę etykieta (mała, szara) + wartość (większa, pogrubiona).
// Używany do prezentacji danych kontaktu: email, telefon, miejscowość, urodziny.

@Composable
fun ContactInfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 18.sp,
            lineHeight = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// ── Komponent 3: AppBar ───────────────────────────────────────────────────────
//
// Pasek górny ekranu szczegółów kontaktu.
// Po lewej: przycisk wstecz (←), po prawej: przycisk ulubiony (★).
// Kolor tła: primary z motywu aplikacji.

@Composable
fun ContactDetailsAppBar(
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(top = topPadding)
            .height(64.dp)
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Wstecz",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
        IconButton(onClick = onFavoriteClick) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Ulubiony",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true)
@Composable
private fun ContactAvatarHeaderPreview() {
    MaterialTheme {
        ContactAvatarHeader(
            name = "Olivia Eklund",
            subtitle = "Siostra",
            imageUrl = null,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactAvatarHeaderWithImagePreview() {
    MaterialTheme {
        ContactAvatarHeader(
            name = "Olivia Eklund",
            subtitle = "Siostra",
            imageUrl = "https://picsum.photos/seed/olivia/300/300",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactInfoRowPreview() {
    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            ContactInfoRow(label = "Adres email",  value = "olivia.eklund@example.com")
            ContactInfoRow(label = "Telefon",      value = "+48 500 600 700")
            ContactInfoRow(label = "Miejscowość",  value = "Kraków")
            ContactInfoRow(label = "Urodziny",     value = "9 czerwca")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactDetailsAppBarPreview() {
    MaterialTheme {
        ContactDetailsAppBar(
            onBackClick = {},
            onFavoriteClick = {}
        )
    }
}
