package home

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.wannabet.app.R
import com.wannabet.app.core.designsystem.component.CardShape
import com.wannabet.app.core.designsystem.component.NotificationCardType
import com.wannabet.app.core.designsystem.component.WannaBetIconButton
import com.wannabet.app.core.designsystem.component.WannaBetNotificationCard
import com.wannabet.app.core.designsystem.component.WannaBetPrimaryButton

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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ten gorny pasek (avatar itd)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CardShape)
                            .background(MaterialTheme.colorScheme.primary)
                    ) {
                        Text(
                            text = "BK",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Bartek_99",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    WannaBetIconButton(
                        icon = Icons.Rounded.Notifications,
                        contentDescription = "Powiadomienia",
                        badgeCount = 8,
                        onClick = onNotificationsClick
                    )
                    WannaBetIconButton(
                        icon = Icons.Rounded.Settings,
                        contentDescription = "Ustawienia",
                        onClick = onSettingsClick
                    )
                }
            }

            // glowny przycisk cta
            WannaBetPrimaryButton(
                text = "HOSTUJ GRĘ",
                icon = Icons.Rounded.AddCircle,
                onClick = onHostGameClick,
                modifier = Modifier.fillMaxWidth()
            )

            // karty aktywnosci i powiadomien
            WannaBetNotificationCard(
                type = NotificationCardType.USER_ACTION,
                metaLabel = "• Domówka u Kuby",
                badgeText = "ZOSTAŁO 14:20",
                title = "Utworzono zakład – obstaw!",
                subtitle = "„Czy Bartek zbije dzisiaj szklankę?”",
                primaryActionText = "Wejdź i obstaw →",
                onPrimaryAction = { onOpenRoomClick("ROOM-123") }
            )

            WannaBetNotificationCard(
                type = NotificationCardType.VETO_WINDOW,
                metaLabel = "• Domówka u Kuby",
                badgeText = "WETO 00:38",
                title = "Rozstrzygnięto zakład",
                subtitle = "Kuba wskazał: TAK • „Marek zaśpiewa karaoke?”",
                primaryActionText = "Sprawdź / Veto →",
                onPrimaryAction = { onOpenRoomClick("ROOM-123") }
            )

            WannaBetNotificationCard(
                type = NotificationCardType.RESULT_INFO,
                metaLabel = "• Grupa Ziomki",
                badgeText = "NOWY • 12m",
                title = "Stworzono nowy zakład",
                subtitle = "„Kto spóźni się na kręgle?”",
                secondaryActionText = "Otwórz",
                onSecondaryAction = onActiveGamesClick
            )

            Spacer(modifier = Modifier.size(64.dp))
        }

        // dołacz przycisk z nowym wektorem QR
        FloatingActionButton(
            onClick = onJoinCodeClick,
            shape = CircleShape,
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_wb_qr),
                    contentDescription = "Dołącz kodem",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "DOŁĄCZ",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}