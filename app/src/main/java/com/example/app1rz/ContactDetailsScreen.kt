package com.example.app1rz

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ContactDetailsScreen(
    contact: ContactData,
    onBackClick: () -> Unit = {}
) {
    val context = LocalContext.current

    val phone   = "+48 500 600 700"
    val email   = "${contact.firstName.lowercase()}.${contact.lastName.lowercase()}@gmail.com"
    val city    = "Kraków"
    val birthday = "9 czerwca"

    Column(modifier = Modifier.fillMaxSize()) {

        // ── AppBar ───────────────────────────────────────────────────────────
        ContactDetailsAppBar(
            onBackClick = onBackClick,
            onFavoriteClick = {}
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(18.dp))

            // ── Avatar + imię + relacja ──────────────────────────────────────
            ContactAvatarHeader(
                name = "${contact.firstName} ${contact.lastName}",
                subtitle = if (contact.isFavorite) "Ulubiony kontakt" else "Kontakt",
                imageUrl = contact.imageUrl
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ── Przyciski akcji: zadzwoń / wyślij email ──────────────────────
            ContactActionButtons(
                onCallClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                    context.startActivity(intent)
                },
                onEmailClick = {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email"))
                    context.startActivity(intent)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ── Dane kontaktowe (klucz-wartość) ─────────────────────────────
            Column(modifier = Modifier.fillMaxWidth()) {
                ContactInfoRow(label = "Adres email",  value = email)
                ContactInfoRow(label = "Telefon",      value = phone)
                ContactInfoRow(label = "Miejscowość",  value = city)
                ContactInfoRow(label = "Urodziny",     value = birthday)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Mapa + przycisk Edytuj ───────────────────────────────────────
            ContactMapWithEditButton(
                onEditClick = { /* TODO: nawigacja do edycji */ }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ── Przyciski: Zadzwoń + Email ────────────────────────────────────────────────

@Composable
fun ContactActionButtons(
    onCallClick: () -> Unit,
    onEmailClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ActionSquareButton(onClick = onCallClick) {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Zadzwoń",
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
        ActionSquareButton(onClick = onEmailClick) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Wyślij email",
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun ActionSquareButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.size(72.dp),
        color = MaterialTheme.colorScheme.primary,
        shape = RoundedCornerShape(8.dp),
        shadowElevation = 2.dp,
        onClick = onClick
    ) {
        Box(contentAlignment = Alignment.Center) { content() }
    }
}

// ── Mapa z przyciskiem Edytuj ─────────────────────────────────────────────────

@Composable
fun ContactMapWithEditButton(
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        MapCanvas(modifier = Modifier.fillMaxSize())

        Button(
            onClick = onEditClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .height(56.dp)
                .width(110.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Edytuj",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ── Mapa rysowana przez Canvas (Kraków) ───────────────────────────────────────

@Composable
private fun MapCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.background(Color(0xFFFFFBF4))) {
        val w = size.width
        val h = size.height

        // Tereny
        drawRect(Color(0xFFE6F2EA), topLeft = Offset(0f, h * 0.33f), size = Size(w * 0.46f, h * 0.67f))
        drawRect(Color(0xFFF9F0E0), topLeft = Offset(w * 0.33f, 0f), size = Size(w * 0.67f, h * 0.52f))
        drawRect(Color(0xFFE9EEF2), topLeft = Offset(0f, 0f), size = Size(w * 0.28f, h * 0.47f))

        // Ulice
        drawRoad(Offset(w * 0.04f, h * 0.07f), Offset(w * 0.96f, h * 0.05f))
        drawRoad(Offset(w * 0.06f, h * 0.87f), Offset(w * 0.94f, h * 0.82f))
        drawRoad(Offset(w * 0.16f, 0f),         Offset(w * 0.31f, h))
        drawRoad(Offset(w * 0.41f, 0f),         Offset(w * 0.57f, h))
        drawRoad(Offset(0f, h * 0.55f),         Offset(w,          h * 0.33f))

        // POI
        listOf(
            Offset(w * 0.15f, h * 0.20f),
            Offset(w * 0.30f, h * 0.56f),
            Offset(w * 0.70f, h * 0.22f),
            Offset(w * 0.85f, h * 0.62f)
        ).forEach { drawCircle(Color(0xFF2FBCD2), radius = 5.dp.toPx(), center = it) }

        // Pin lokalizacji
        drawCircle(Color.Black, radius = 13.dp.toPx(), center = Offset(w * 0.50f, h * 0.47f))
        val pin = Path().apply {
            moveTo(w * 0.50f, h * 0.61f)
            lineTo(w * 0.45f, h * 0.49f)
            lineTo(w * 0.55f, h * 0.49f)
            close()
        }
        drawPath(pin, Color.Black)
        drawCircle(Color.White, radius = 4.dp.toPx(), center = Offset(w * 0.50f, h * 0.47f))
    }
}

private fun DrawScope.drawRoad(start: Offset, end: Offset) {
    drawLine(Color.White,         start, end, strokeWidth = 9.dp.toPx(), cap = StrokeCap.Round)
    drawLine(Color(0xFFD9DEE2),   start, end, strokeWidth = 1.dp.toPx(), cap = StrokeCap.Round)
}

// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ContactDetailsScreenPreview() {
    MaterialTheme {
        ContactDetailsScreen(
            contact = ContactData(
                firstName = "Olivia",
                lastName = "Eklund",
                isFavorite = true,
                imageUrl = null
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactActionButtonsPreview() {
    MaterialTheme {
        ContactActionButtons(onCallClick = {}, onEmailClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactMapWithEditButtonPreview() {
    MaterialTheme {
        ContactMapWithEditButton(onEditClick = {})
    }
}
