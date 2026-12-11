package com.m57.hermescontrol.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.m57.hermescontrol.HistoryScreen
import com.m57.hermescontrol.NavigationController
import com.m57.hermescontrol.R
import com.m57.hermescontrol.data.local.AuthManager
import com.m57.hermescontrol.data.model.SessionInfo
import com.m57.hermescontrol.data.remote.ApiClient
import com.m57.hermescontrol.data.remote.NetworkResult
import com.m57.hermescontrol.data.remote.safeApiRead
import com.m57.hermescontrol.data.ws.ChangeEventHub
import com.m57.hermescontrol.data.ws.ChangeEvents
import com.m57.hermescontrol.data.ws.ConnectionStatus
import com.m57.hermescontrol.data.ws.HermesWsClient
import com.m57.hermescontrol.ui.sessions.activityEpochSeconds
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlinx.coroutines.flow.filter

private const val RECENT_LIMIT = 40
private const val WEEK_DAYS = 7L

private enum class AgeBucket { TODAY, YESTERDAY, WEEK, OLDER }

private fun bucketFor(epochSeconds: Double?): AgeBucket {
    if (epochSeconds == null) return AgeBucket.OLDER
    val zone = ZoneId.systemDefault()
    val day = Instant.ofEpochSecond(epochSeconds.toLong()).atZone(zone).toLocalDate()
    val days = ChronoUnit.DAYS.between(day, Instant.now().atZone(zone).toLocalDate())
    return when {
        days <= 0L -> AgeBucket.TODAY
        days == 1L -> AgeBucket.YESTERDAY
        days <= WEEK_DAYS -> AgeBucket.WEEK
        else -> AgeBucket.OLDER
    }
}

/** ChatGPT-style drawer head: New chat, History, then recent chats grouped by day. */
@Composable
internal fun DrawerChatHistory(onItemClick: () -> Unit) {
    var sessions by remember { mutableStateOf<List<SessionInfo>>(emptyList()) }
    val dataScope by AuthManager.dataScopeFlow.collectAsState()
    val wsStatus by HermesWsClient.connectionStatus.collectAsState()

    LaunchedEffect(dataScope, wsStatus) {
        if (dataScope == null || wsStatus != ConnectionStatus.CONNECTED) return@LaunchedEffect

        suspend fun load() {
            val result =
                safeApiRead {
                    ApiClient.hermesApi.getSessions(limit = RECENT_LIMIT, order = "recent", excludeSources = "cron")
                }
            if (result is NetworkResult.Success) {
                val list = runCatching { result.data.sessions }.getOrNull().orEmpty()
                sessions = list.filter { (it.message_count ?: 1) > 0 }
            }
        }
        load()
        ChangeEventHub.events.filter { it.type == ChangeEvents.SESSIONS }.collect { load() }
    }

    DrawerActionRow(
        icon = { Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(20.dp)) },
        label = stringResource(R.string.drawer_new_chat),
        onClick = {
            onItemClick()
            NavigationController.openNewChat()
        },
    )
    DrawerActionRow(
        icon = { Icon(Icons.Filled.History, contentDescription = null, modifier = Modifier.size(20.dp)) },
        label = stringResource(R.string.drawer_history),
        onClick = {
            onItemClick()
            NavigationController.navigateTo(HistoryScreen)
        },
    )

    val grouped = sessions.groupBy { bucketFor(it.activityEpochSeconds()) }
    for (bucket in AgeBucket.entries) {
        val items = grouped[bucket].orEmpty()
        if (items.isEmpty()) continue
        Text(
            text =
                stringResource(
                    when (bucket) {
                        AgeBucket.TODAY -> R.string.drawer_group_today
                        AgeBucket.YESTERDAY -> R.string.drawer_group_yesterday
                        AgeBucket.WEEK -> R.string.drawer_group_week
                        AgeBucket.OLDER -> R.string.drawer_group_older
                    },
                ),
            modifier = Modifier.padding(start = 20.dp, top = 14.dp, bottom = 4.dp, end = 16.dp),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold,
        )
        val untitled = stringResource(R.string.drawer_untitled_chat)
        items.forEach { session ->
            val title =
                session.title?.takeIf { it.isNotBlank() }
                    ?: session.display_name?.takeIf { it.isNotBlank() }
                    ?: session.preview?.takeIf { it.isNotBlank() }
                    ?: untitled
            Text(
                text = title,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            onItemClick()
                            NavigationController.openChatSession(session.id)
                        }.padding(horizontal = 12.dp, vertical = 10.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun DrawerActionRow(
    icon: @Composable () -> Unit,
    label: String,
    onClick: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        icon()
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
    Spacer(modifier = Modifier.height(0.dp))
}
