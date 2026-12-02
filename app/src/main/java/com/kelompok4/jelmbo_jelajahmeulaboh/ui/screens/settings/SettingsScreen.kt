package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kelompok4.jelmbo_jelajahmeulaboh.R

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var activeDialog by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title & Subtitle (Identical in position & spacing to Explore, Favorite, Plan screens)
        item {
            Column {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(id = R.string.settings_title),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(id = R.string.settings_about_sub),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Theme Mode Banner Card
        item {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    MaterialTheme.colorScheme.surface
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.DarkMode,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(id = R.string.settings_dark_mode),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = stringResource(id = R.string.settings_dark_mode_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = uiState.isDarkMode,
                            onCheckedChange = { viewModel.setDarkMode(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.primary,
                                checkedTrackColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }

        // Menu Cards Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SettingsMenuCard(
                    icon = Icons.Default.HelpOutline,
                    title = stringResource(id = R.string.settings_guide),
                    subtitle = stringResource(id = R.string.settings_guide_sub),
                    onClick = { activeDialog = "guide" }
                )
                SettingsMenuCard(
                    icon = Icons.Default.Info,
                    title = stringResource(id = R.string.settings_about_app),
                    subtitle = stringResource(id = R.string.settings_about_sub),
                    onClick = { activeDialog = "about" }
                )
                SettingsMenuCard(
                    icon = Icons.Default.Lock,
                    title = stringResource(id = R.string.settings_privacy),
                    subtitle = stringResource(id = R.string.settings_privacy_sub),
                    onClick = { activeDialog = "privacy" }
                )
                SettingsMenuCard(
                    icon = Icons.Default.MailOutline,
                    title = stringResource(id = R.string.settings_contact),
                    subtitle = stringResource(id = R.string.settings_contact_sub),
                    onClick = { activeDialog = "contact" }
                )
            }
        }

        // Version Footer Card
        item {
            ElevatedCard(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(id = R.string.app_version),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(id = R.string.settings_developer_info),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    // Active Dialogs
    when (activeDialog) {
        "guide" -> {
            AlertDialog(
                onDismissRequest = { activeDialog = null },
                title = { Text(stringResource(id = R.string.settings_guide)) },
                text = {
                    Text(
                        "1. Gunakan Beranda & Jelajahi untuk menemukan destinasi wisata, situs sejarah, dan kuliner khas Meulaboh.\n\n" +
                        "2. Tekan ikon Hati untuk menyimpan destinasi ke daftar Favorit Anda.\n\n" +
                        "3. Tekan 'Simpan ke Rencana' untuk membuat jadwal perjalanan di menu Rencana Kunjungan.\n\n" +
                        "4. Aktifkan Mode Tampilan untuk kenyamanan membaca di malam hari."
                    )
                },
                confirmButton = {
                    TextButton(onClick = { activeDialog = null }) {
                        Text("Mengerti")
                    }
                }
            )
        }
        "about" -> {
            AlertDialog(
                onDismissRequest = { activeDialog = null },
                title = { Text(stringResource(id = R.string.settings_about_app)) },
                text = {
                    Text(
                        stringResource(id = R.string.app_description) + "\n\n" +
                        stringResource(id = R.string.settings_developer_info) + "\n" +
                        "Anggota: T. Tandi Pratama, Lefil Muckhamil, Mutia Wati, Nazla Chairunisa, Natijah Illiyin Nasution.\n" +
                        "Universitas Teuku Umar (2026)."
                    )
                },
                confirmButton = {
                    TextButton(onClick = { activeDialog = null }) {
                        Text("Tutup")
                    }
                }
            )
        }
        "privacy" -> {
            AlertDialog(
                onDismissRequest = { activeDialog = null },
                title = { Text(stringResource(id = R.string.settings_privacy)) },
                text = {
                    Text(
                        "Aplikasi JelMbo menjaga privasi data Anda. Seluruh data destinasi favorit dan rencana kunjungan disimpan secara lokal di perangkat Anda menggunakan Room Database & DataStore Preferences, tanpa mengirimkan data pribadi Anda ke server pihak ketiga."
                    )
                },
                confirmButton = {
                    TextButton(onClick = { activeDialog = null }) {
                        Text("Tutup")
                    }
                }
            )
        }
        "contact" -> {
            AlertDialog(
                onDismissRequest = { activeDialog = null },
                title = { Text(stringResource(id = R.string.settings_contact)) },
                text = {
                    Text("Punya kritik, saran, atau masukan untuk pengembangan aplikasi JelMbo? Kirimkan tanggapan Anda langsung ke tim pengembang.")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            activeDialog = null
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:kelompok4.pbm.utu@gmail.com")
                                putExtra(Intent.EXTRA_SUBJECT, "Kritik & Saran Aplikasi JelMbo")
                            }
                            context.startActivity(Intent.createChooser(intent, "Kirim Email"))
                        }
                    ) {
                        Text("Kirim Email")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { activeDialog = null }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}

@Composable
fun SettingsMenuCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    ElevatedCard(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
