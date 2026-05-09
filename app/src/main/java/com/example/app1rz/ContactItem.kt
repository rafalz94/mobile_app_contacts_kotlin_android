package com.example.app1rz

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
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
import coil3.compose.AsyncImage

data class ContactData(
    val firstName: String,
    val lastName: String,
    val isFavorite: Boolean,
    val imageUrl: String? = null
)

@Composable
fun ContactItem(
    data: ContactData,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            ContactAvatar(
                imageUrl = data.imageUrl,
                contentDescription = "${data.firstName} ${data.lastName}"
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "${data.firstName} ${data.lastName}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        if (data.isFavorite) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Ulubiony",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ContactAvatar(
    imageUrl: String?,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    if (imageUrl != null) {
        AsyncImage(
            model = imageUrl,
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(48.dp)
                .clip(CircleShape)
                .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
        )
    } else {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = contentDescription,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier
                .size(48.dp)
                .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
                .padding(8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactItemFavoritePreview() {
    MaterialTheme {
        ContactItem(
            data = ContactData(
                firstName = "Izabella",
                lastName = "Tabakova",
                isFavorite = true,
                imageUrl = null
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactItemRegularPreview() {
    MaterialTheme {
        ContactItem(
            data = ContactData(
                firstName = "Hubert",
                lastName = "Polo",
                isFavorite = false,
                imageUrl = null
            )
        )
    }
}
