package com.lagradost.cloudstream3.desktop.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ShortcutItem(val key: String, val description: String)
data class ShortcutSection(val category: String, val items: List<ShortcutItem>)

@Composable
fun PlayerShortcutsModal(
    show: Boolean,
    onDismissRequest: () -> Unit,
) {
    val sections = listOf(
        ShortcutSection(
            category = "Oynatma ve hız",
            items = listOf(
                ShortcutItem("Space / K", "Oynat / Duraklat"),
                ShortcutItem("+ / ]", "Hızlandır (+0.25x)"),
                ShortcutItem("- / [", "Yavaşlat (-0.25x)"),
                ShortcutItem("Backspace", "Hızı 1.0x yap"),
                ShortcutItem("F / Çift tıklama", "Tam ekran aç/kapat"),
                ShortcutItem("Esc / Q", "Oynatıcıdan çık"),
            ),
        ),
        ShortcutSection(
            category = "Gezinme ve sarma",
            items = listOf(
                ShortcutItem("← / →", "±10 saniye sar"),
                ShortcutItem("Shift + ← / →", "±2 saniye sar"),
                ShortcutItem("Ctrl + →", "85 sn atla (giriş)"),
                ShortcutItem("0 – 9", "0% – 90% konumuna atla"),
            ),
        ),
        ShortcutSection(
            category = "Ses",
            items = listOf(
                ShortcutItem("↑ / ↓", "Ses ±5%"),
                ShortcutItem("M", "Sesi kapat / aç"),
                ShortcutItem("# / A", "Ses dilini değiştir"),
            ),
        ),
        ShortcutSection(
            category = "Altyazı ve senkron",
            items = listOf(
                ShortcutItem("C", "Altyazıyı değiştir"),
                ShortcutItem("V", "Altyazı aç / kapat"),
                ShortcutItem("Z / X", "Altyazı gecikmesi (±100 ms)"),
            ),
        ),
    )

    CloudstreamCustomDialog(
        show = show,
        onDismissRequest = onDismissRequest,
        modifier = Modifier
            .fillMaxWidth(0.70f)
            .fillMaxHeight(0.75f)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF10111A))
            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(16.dp))
            .padding(24.dp),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Keyboard,
                        contentDescription = "Kısayollar",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp),
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Oynatıcı klavye kısayolları",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
                DesktopIconButton(onClick = onDismissRequest) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Kapat",
                        tint = Color.White.copy(alpha = 0.7f),
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.08f))
            Spacer(modifier = Modifier.height(16.dp))

            // Scrollable Grid of Sections
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                sections.forEach { section ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = section.category.uppercase(),
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.White.copy(alpha = 0.03f))
                                .border(1.dp, Color.White.copy(alpha = 0.06f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 14.dp, vertical = 6.dp),
                        ) {
                            section.items.forEachIndexed { index, item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = item.description,
                                        color = Color.White.copy(alpha = 0.85f),
                                        fontSize = 13.sp,
                                    )

                                    // Key badge
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color.White.copy(alpha = 0.08f))
                                            .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                            .padding(horizontal = 8.dp, vertical = 3.dp),
                                    ) {
                                        Text(
                                            text = item.key,
                                            color = Color.White,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                        )
                                    }
                                }
                                if (index < section.items.lastIndex) {
                                    HorizontalDivider(color = Color.White.copy(alpha = 0.04f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
