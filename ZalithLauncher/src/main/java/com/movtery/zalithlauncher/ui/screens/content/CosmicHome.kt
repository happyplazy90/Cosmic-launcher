/*
 * Cosmic Launcher (Unofficial Modified Version of Zalith Launcher 2), 2026.
 * Licensed under GPL-3.0, see LICENSE.
 */
package com.movtery.zalithlauncher.ui.screens.content

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.movtery.zalithlauncher.R

private val Red = Color(0xFFFF2936)
private val Panel = Brush.verticalGradient(listOf(Color(0xF02D070C), Color(0xFA090305)))

@Composable
private fun CosmicCard(
    title: String, value: String, icon: Int, modifier: Modifier, onClick: () -> Unit
) {
    val shape = RoundedCornerShape(13.dp)
    Row(
        modifier.heightIn(min = 50.dp).clip(shape).background(Panel).border(1.dp, Red, shape)
            .clickable(role = Role.Button, onClick = onClick).padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (icon == R.drawable.cosmic_badge) {
            Image(painterResource(icon), null, Modifier.size(32.dp))
        } else {
            Icon(painterResource(icon), null, Modifier.size(24.dp), tint = Red)
        }
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.LightGray, fontSize = 11.sp, lineHeight = 14.sp,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(value, color = Color.White, fontSize = 14.sp, lineHeight = 18.sp,
                fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Icon(painterResource(R.drawable.ic_keyboard_arrow_right), null, Modifier.size(18.dp), tint = Color.White)
    }
}

@Composable
private fun PlayButton(onPlay: () -> Unit) {
    val shape = CutCornerShape(50)
    val shine = Brush.verticalGradient(listOf(Red, Color(0xFFAD000B), Red))
    Row(
        Modifier.fillMaxWidth(.86f).heightIn(min = 52.dp).clip(shape).background(shine)
            .border(2.dp, Color.White, shape).clickable(role = Role.Button, onClick = onPlay),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(R.drawable.ic_play_arrow_filled), null, Modifier.size(32.dp), tint = Color.White)
        Text("PLAY", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
    }
}

@Composable
fun CosmicHome(
    versionName: String,
    userName: String,
    onPlay: () -> Unit,
    onVersions: () -> Unit,
    onAccount: () -> Unit,
    onVersionSettings: () -> Unit,
    onDownload: () -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxSize().background(Color.Black)) {
        val stacked = maxWidth < 560.dp
        val height = maxHeight
        Image(painterResource(R.drawable.cosmic_sky), null, Modifier.matchParentSize(),
            contentScale = ContentScale.Crop, alignment = Alignment.CenterEnd)
        Box(Modifier.matchParentSize().background(Brush.verticalGradient(
            listOf(Color.Transparent, Color.Transparent, Color(0xED090305))
        )))
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = height)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Bottom)
        ) {
            Column(
                Modifier.fillMaxWidth(if (stacked) 1f else .49f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(painterResource(R.drawable.cosmic_title), "Cosmic Launcher",
                    Modifier.fillMaxWidth().height((height - if (stacked) 330.dp else 205.dp).coerceAtLeast(80.dp)),
                    contentScale = ContentScale.Fit)
                CosmicCard("Minecraft version", versionName, R.drawable.ic_folder_filled, Modifier.fillMaxWidth(), onVersions)
                PlayButton(onPlay)
            }
            if (stacked) {
                CosmicCard("Account", userName, R.drawable.cosmic_badge, Modifier.fillMaxWidth(), onAccount)
                CosmicCard("Version settings", "Manage mods", R.drawable.ic_settings_filled, Modifier.fillMaxWidth(), onVersionSettings)
                CosmicCard("Downloads", "Install Minecraft", R.drawable.ic_download_2_filled, Modifier.fillMaxWidth(), onDownload)
            } else {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    CosmicCard("Account", userName, R.drawable.cosmic_badge, Modifier.weight(1f), onAccount)
                    CosmicCard("Version settings", "Manage mods", R.drawable.ic_settings_filled, Modifier.weight(1f), onVersionSettings)
                    CosmicCard("Downloads", "Install Minecraft", R.drawable.ic_download_2_filled, Modifier.weight(1f), onDownload)
                }
            }
            Text("Unofficial Modified Version of Zalith Launcher 2", Modifier.align(Alignment.CenterHorizontally),
                color = Color.LightGray, fontSize = 10.sp, lineHeight = 12.sp)
        }
    }
}

@Composable
fun CosmicLoading(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().background(Color.Black)) {
        Image(painterResource(R.drawable.cosmic_sky), null, Modifier.matchParentSize(),
            contentScale = ContentScale.Crop, alpha = .4f)
        Column(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Image(painterResource(R.drawable.cosmic_title), "Cosmic Launcher",
                Modifier.weight(1f).fillMaxWidth(), contentScale = ContentScale.Fit)
            Text("Loading… Please wait!", color = Color.White, fontWeight = FontWeight.Bold)
            LinearProgressIndicator(Modifier.fillMaxWidth(.56f), color = Red, trackColor = Color.DarkGray)
            Text("Unofficial Modified Version of Zalith Launcher 2", color = Color.LightGray, fontSize = 10.sp)
        }
    }
}
