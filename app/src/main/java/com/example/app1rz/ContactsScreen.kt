package com.example.app1rz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

// ── Dane przykładowe ──────────────────────────────────────────────────────────

data class ProfileData(
    val name: String,
    val email: String,
    val imageUrl: String? = null
)

val sampleProfile = ProfileData(
    name = "Simon",
    email = "simon@gmail.com",
    imageUrl = "https://picsum.photos/seed/simon/100/100"
)

val sampleRecentContacts = listOf(
    ContactData("Olivia", "Eklund",   isFavorite = false, imageUrl = "https://picsum.photos/seed/olivia/100/100"),
    ContactData("Dina",   "Nowak",    isFavorite = false, imageUrl = "https://picsum.photos/seed/dina/100/100"),
    ContactData("Tom",    "Kowalski", isFavorite = false, imageUrl = "https://picsum.photos/seed/tom/100/100")
)

val sampleContactList = listOf(
    ContactData("Izabella", "Tabakova", isFavorite = true,  imageUrl = "https://picsum.photos/seed/iz/100/100"),
    ContactData("Carmen",   "Beltran",  isFavorite = true,  imageUrl = "https://picsum.photos/seed/carmen/100/100"),
    ContactData("Hubert",   "Polo",     isFavorite = false, imageUrl = "https://picsum.photos/seed/hubert/100/100"),
    ContactData("Alex",     "Edwards",  isFavorite = false, imageUrl = "https://picsum.photos/seed/alex/100/100"),
    ContactData("Evelyn",   "Allen",    isFavorite = false, imageUrl = "https://picsum.photos/seed/evelyn/100/100"),
    ContactData("Dave",     "Butler",   isFavorite = false, imageUrl = "https://picsum.photos/seed/dave/100/100"),
    ContactData("Maria",    "Illescas", isFavorite = false, imageUrl = "https://picsum.photos/seed/maria/100/100"),
    ContactData("Daisy",    "Murphy",   isFavorite = false, imageUrl = "https://picsum.photos/seed/daisy/100/100")
)

// ── Główny ekran ──────────────────────────────────────────────────────────────

@Composable
fun ContactsScreen(
    profile: ProfileData = sampleProfile,
    recentContacts: List<ContactData> = sampleRecentContacts,
    contacts: List<ContactData> = sampleContactList,
    onProfileClick: () -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedContact by remember { mutableStateOf<ContactData?>(null) }

    // Jeśli kontakt wybrany — pokaż ekran szczegółów
    selectedContact?.let { contact ->
        ContactDetailsScreen(
            contact = contact,
            onBackClick = { selectedContact = null }
        )
        return
    }

    val filteredContacts = remember(searchQuery, contacts) {
        if (searchQuery.isBlank()) contacts
        else contacts.filter {
            "${it.firstName} ${it.lastName}".contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        floatingActionButton = {
            AddContactFab(onClick = onAddClick)
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // 1. Pasek wyszukiwania
            item {
                ContactSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }

            // 2. Karta profilu zalogowanego użytkownika
            item {
                ProfileCard(
                    profile = profile,
                    onClick = onProfileClick,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            // 3. Sekcja "Ostatnie"
            if (searchQuery.isBlank()) {
                item {
                    RecentContactsSection(
                        contacts = recentContacts,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }

            // 4. Nagłówek "Kontakty"
            item {
                SectionHeader(
                    title = "Kontakty",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            // 5. Lista kontaktów z dividerami (ContactItem z ContactItem.kt)
            items(filteredContacts) { contact ->
                ContactItem(
                    data = contact,
                    onClick = { selectedContact = contact }
                )
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }

            if (filteredContacts.isEmpty()) {
                item {
                    Text(
                        text = "Brak wyników dla \"$searchQuery\"",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ── Dodatkowy komponent 1: SearchBar ─────────────────────────────────────────

@Composable
fun ContactSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = {
            Text(
                text = "Szukaj kontaktu",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Szukaj",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(32.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        )
    )
}

// ── Dodatkowy komponent 2: ProfileCard ───────────────────────────────────────

@Composable
fun ProfileCard(
    profile: ProfileData,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar profilu
        if (profile.imageUrl != null) {
            AsyncImage(
                model = profile.imageUrl,
                contentDescription = profile.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
            )
        } else {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = profile.name,
                modifier = Modifier
                    .size(56.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
                    .padding(8.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = profile.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = profile.email,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = "Przejdź do profilu",
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ── Dodatkowy komponent 3: RecentContactsSection ─────────────────────────────

@Composable
fun RecentContactsSection(
    contacts: List<ContactData>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        SectionHeader(
            title = "Ostatnie",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(contacts) { contact ->
                RecentContactCard(contact = contact)
            }
        }
    }
}

// ── Dodatkowy komponent 4: RecentContactCard ─────────────────────────────────

@Composable
fun RecentContactCard(
    contact: ContactData,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .width(88.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (contact.imageUrl != null) {
            AsyncImage(
                model = contact.imageUrl,
                contentDescription = "${contact.firstName} ${contact.lastName}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
            )
        } else {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "${contact.firstName} ${contact.lastName}",
                modifier = Modifier.size(56.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = contact.firstName,
            style = MaterialTheme.typography.bodySmall,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// ── Dodatkowy komponent 5: SectionHeader ─────────────────────────────────────

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
}

// ── Dodatkowy komponent 6: AddContactFab ─────────────────────────────────────

@Composable
fun AddContactFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(16.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Dodaj kontakt"
        )
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ContactsScreenPreview() {
    MaterialTheme {
        ContactsScreen()
    }
}

@Preview(showBackground = true)
@Composable
private fun ContactSearchBarPreview() {
    MaterialTheme {
        ContactSearchBar(query = "", onQueryChange = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileCardPreview() {
    MaterialTheme {
        ProfileCard(
            profile = ProfileData(
                name = "Simon",
                email = "simon@gmail.com",
                imageUrl = null
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RecentContactsPreview() {
    MaterialTheme {
        RecentContactsSection(contacts = sampleRecentContacts)
    }
}

@Preview(showBackground = true)
@Composable
private fun RecentContactCardPreview() {
    MaterialTheme {
        RecentContactCard(
            contact = ContactData("Olivia", "Eklund", isFavorite = false, imageUrl = null)
        )
    }
}
