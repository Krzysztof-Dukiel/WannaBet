package home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.wannabet.app.core.designsystem.component.CardShape
import com.wannabet.app.core.designsystem.component.WannaBetHighlightButton
import com.wannabet.app.core.designsystem.component.WannaBetPrimaryButton
import com.wannabet.app.core.designsystem.component.WannaBetStatusBadge
import com.wannabet.app.core.designsystem.theme.WannaBetColors

@Composable
fun HomeScreen(
    onHostGameClick: () -> Unit,
    onOpenRoomClick: (String) -> Unit,
    onActiveGamesClick: () -> Unit,
    onFriendsClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onJoinCodeClick: () -> Unit,
    onNotificationsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // 1. GÓRNY PASEK: Profil po lewej, Powiadomienia (zamiast monet!) + Ustawienia po prawej
        HomeTopBar(
            userName = "Bartek_99",
            initials = "BK",
            unreadNotifications = 8,
            onNotificationsClick = onNotificationsClick,
            onSettingsClick = onSettingsClick
        )

        // 2. GŁÓWNY PRZYCISK CTA (z Zadania 2)
        WannaBetPrimaryButton(
            text = "HOSTUJ GRĘ",
            icon = Icons.Rounded.AddCircle,
            onClick = onHostGameClick,
            modifier = Modifier.fillMaxWidth()
        )

        // 3. KARTA OSTATNIEJ AKTYWNOŚCI (z odznaką i przyciskiem Highlight z Zadania 2)
        RecentActivityCard(
            roomName = "Domówka u Kuby",
            details = "6 graczy • 2 aktywne zakłady • 1 250 pkt",
            onEnterRoomClick = { onOpenRoomClick("ROOM-123") }
        )

        // 4. SYMETRYCZNA SIATKA 2x2 NA DOLE
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                HomeGridTile(
                    title = "Aktywne gry",
                    icon = Icons.Rounded.PlayArrow,
                    iconBgColor = MaterialTheme.colorScheme.primary,
                    iconTint = MaterialTheme.colorScheme.onPrimary,
                    badgeText = "3",
                    onClick = onActiveGamesClick,
                    modifier = Modifier.weight(1f)
                )
                HomeGridTile(
                    title = "Znajomi",
                    icon = Icons.Rounded.Person,
                    iconBgColor = MaterialTheme.colorScheme.surfaceVariant,
                    iconTint = MaterialTheme.colorScheme.primary,
                    badgeText = "+",
                    badgeContainer = MaterialTheme.colorScheme.secondary,
                    badgeContent = MaterialTheme.colorScheme.onSecondary,
                    onClick = onFriendsClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                HomeGridTile(
                    title = "Historia",
                    icon = Icons.Rounded.DateRange,
                    iconBgColor = MaterialTheme.colorScheme.surfaceVariant,
                    iconTint = MaterialTheme.colorScheme.primary,
                    badgeText = "68%",
                    onClick = onHistoryClick,
                    modifier = Modifier.weight(1f)
                )
                HomeGridTile(
                    title = "Dołącz kodem",
                    icon = Icons.Rounded.Add,
                    iconBgColor = MaterialTheme.colorScheme.secondaryContainer,
                    iconTint = MaterialTheme.colorScheme.primary,
                    badgeText = "QR",
                    badgeContainer = WannaBetColors.extended.accentVeto,
                    badgeContent = Color.White,
                    onClick = onJoinCodeClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun HomeTopBar(
    userName: String,
    initials: String,
    unreadNotifications: Int,
    onNotificationsClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        // Avatar + Nick
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CardShape)
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = initials,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = userName,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Dzwonek powiadomień (zamiast monet!) + Ikona ustawień
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = CardShape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .clip(CardShape)
                    .clickable(onClick = onNotificationsClick)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Notifications,
                        contentDescription = "Powiadomienia",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    if (unreadNotifications > 0) {
                        Text(
                            text = unreadNotifications.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Surface(
                shape = CardShape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .size(40.dp)
                    .clip(CardShape)
                    .clickable(onClick = onSettingsClick)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = "Ustawienia",
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun RecentActivityCard(
    roomName: String,
    details: String,
    onEnterRoomClick: () -> Unit
) {
    Surface(
        shape = CardShape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "OSTATNIA AKTYWNOŚĆ",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                WannaBetStatusBadge(
                    text = "IMPREZA • LIVE",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary,
                    showDot = true
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = roomName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = details,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            WannaBetHighlightButton(
                text = "Przejdź do pokoju",
                trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = onEnterRoomClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun HomeGridTile(
    title: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTint: Color,
    badgeText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badgeContainer: Color = MaterialTheme.colorScheme.surfaceVariant,
    badgeContent: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Surface(
        shape = CardShape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .clip(CardShape)
            .clickable(onClick = onClick)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            // Mała odznaka w prawym górnym rogu kafelka
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .clip(CircleShape)
                    .background(badgeContainer)
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = badgeContent
                )
            }

            // Ikona + tytuł wyśrodkowane
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CardShape)
                        .background(iconBgColor)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}