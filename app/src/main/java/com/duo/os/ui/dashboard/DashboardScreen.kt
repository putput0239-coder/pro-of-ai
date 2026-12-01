package com.duo.os.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.duo.os.core.ConnectionState
import com.duo.os.database.DeviceEntity
import com.duo.os.ui.theme.DuoColors

@Composable
fun DashboardScreen(vm: DashboardViewModel) {
    val state by vm.connectionState.collectAsStateWithLifecycle()
    val devices by vm.pairedDevices.collectAsStateWithLifecycle()

    BoxWithConstraints(
        Modifier.fillMaxSize().background(DuoColors.Background).statusBarsPadding().navigationBarsPadding(),
    ) {
        val wide = maxWidth >= 600.dp // tablet / large layout
        if (wide) {
            Row(
                Modifier.fillMaxSize().padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Header()
                    StatusCard(state)
                    LocalDeviceCard(vm.localName, vm.localShortId)
                    PairedDevicesCard(devices)
                }
                Column(
                    Modifier.weight(1f).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    SectionTitle("Quick actions")
                    QuickActions(tileHeight = 150.dp)
                }
            }
        } else {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Header()
                StatusCard(state)
                LocalDeviceCard(vm.localName, vm.localShortId)
                PairedDevicesCard(devices)
                SectionTitle("Quick actions")
                QuickActions(tileHeight = 110.dp)
            }
        }
    }
}

@Composable
private fun Header() {
    Column {
        Text(
            "DUO OS",
            style = MaterialTheme.typography.headlineLarge.copy(
                brush = Brush.linearGradient(listOf(DuoColors.Primary, DuoColors.Secondary)),
            ),
        )
        Text("Control center", style = MaterialTheme.typography.bodyMedium, color = DuoColors.TextMuted)
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleMedium, color = DuoColors.Text)
}

@Composable
private fun DuoCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(Brush.verticalGradient(listOf(DuoColors.SurfaceHigh, DuoColors.Surface)))
            .padding(18.dp),
        content = content,
    )
}

@Composable
private fun StatusCard(state: ConnectionState) {
    val (label, detail, color) = when (state) {
        is ConnectionState.Offline -> Triple("Offline", "Not connected to another device.", DuoColors.TextMuted)
        is ConnectionState.Connecting -> Triple("Connecting", "Establishing a secure link…", DuoColors.Warning)
        is ConnectionState.Online -> Triple("Online", "Connected to a paired device.", DuoColors.Success)
        is ConnectionState.Error -> Triple("Error", state.reason, DuoColors.Error)
    }
    DuoCard {
        Text("System status", style = MaterialTheme.typography.labelMedium, color = DuoColors.TextMuted)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(12.dp).clip(CircleShape).background(color))
            Spacer(Modifier.size(10.dp))
            Text(label, style = MaterialTheme.typography.titleLarge, color = DuoColors.Text)
        }
        Spacer(Modifier.height(4.dp))
        Text(detail, style = MaterialTheme.typography.bodyMedium, color = DuoColors.TextMuted)
    }
}

@Composable
private fun LocalDeviceCard(name: String, shortId: String) {
    DuoCard {
        Text("This device", style = MaterialTheme.typography.labelMedium, color = DuoColors.TextMuted)
        Spacer(Modifier.height(6.dp))
        Text(name, style = MaterialTheme.typography.titleMedium, color = DuoColors.Text)
        Text("ID $shortId", style = MaterialTheme.typography.bodyMedium, color = DuoColors.TextMuted)
    }
}

@Composable
private fun PairedDevicesCard(devices: List<DeviceEntity>) {
    DuoCard {
        Text("Paired devices", style = MaterialTheme.typography.labelMedium, color = DuoColors.TextMuted)
        Spacer(Modifier.height(6.dp))
        if (devices.isEmpty()) {
            Text(
                "No devices paired yet. QR pairing is added in the next phase.",
                style = MaterialTheme.typography.bodyMedium,
                color = DuoColors.TextMuted,
            )
        } else {
            devices.forEach { d ->
                Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).clip(CircleShape).background(DuoColors.TextMuted))
                    Spacer(Modifier.size(10.dp))
                    Text(d.name, style = MaterialTheme.typography.titleMedium, color = DuoColors.Text)
                }
            }
        }
    }
}

private data class Action(val title: String, val icon: ImageVector, val availability: String)

@Composable
private fun QuickActions(tileHeight: Dp) {
    // Honest placeholders: these features do not exist yet, so the tiles are disabled and say when they arrive.
    val actions = listOf(
        Action("File sharing", Icons.Filled.Share, "Coming in Phase 4"),
        Action("Clipboard", Icons.Filled.Edit, "Coming in Phase 5"),
        Action("Notifications", Icons.Filled.Notifications, "Coming in Phase 6"),
        Action("Settings", Icons.Filled.Settings, "Coming in a later phase"),
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        actions.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { ActionTile(it, tileHeight) }
            }
        }
    }
}

@Composable
private fun RowScope.ActionTile(action: Action, height: Dp) {
    Column(
        Modifier.weight(1f).height(height).clip(RoundedCornerShape(20.dp))
            .background(DuoColors.Surface).padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Icon(action.icon, contentDescription = null, tint = DuoColors.TextMuted)
        Column {
            Text(action.title, style = MaterialTheme.typography.titleMedium, color = DuoColors.Text.copy(alpha = 0.6f))
            Text(action.availability, style = MaterialTheme.typography.labelMedium, color = DuoColors.TextMuted)
        }
    }
}
