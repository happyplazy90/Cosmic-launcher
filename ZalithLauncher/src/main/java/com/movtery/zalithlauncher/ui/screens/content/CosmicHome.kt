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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.movtery.zalithlauncher.R

private val Red = Color(0xFFE50914)
private val Panel = Color(0xE6120305)

@Composable
private fun Art() {
    Image(
        painterResource(R.drawable.cosmic_art), null,
        Modifier.fillMaxSize(), contentScale = ContentScale.Fit, alignment = Alignment.TopCenter
    )
}

@Composable
private fun CosmicCard(title: String, value: String, modifier: Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        modifier.clip(shape).background(Panel).border(1.dp, Red, shape)
            .clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(title, color = Color.LightGray, fontSize = 11.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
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
) {
    Column(
        Modifier.fillMaxSize().background(Color.Black).padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(Modifier.weight(1f).fillMaxWidth()) { Art() }
        Button(
            onClick = onPlay,
            shape = CutCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = Red, contentColor = Color.White),
            modifier = Modifier.width(260.dp).height(52.dp)
        ) { Text("▶  PLAY", fontSize = 22.sp, fontWeight = FontWeight.Black) }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CosmicCard("Account", userName, Modifier.weight(1f), onAccount)
            CosmicCard("Minecraft version", versionName, Modifier.weight(1f), onVersions)
            CosmicCard("Mods aur settings", "Is version ke liye", Modifier.weight(1f), onVersionSettings)
        }
        Text("Unofficial Modified Version of Zalith Launcher 2", color = Color.Gray, fontSize = 10.sp)
    }
}

@Composable
fun CosmicLoading(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().background(Color.Black).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(Modifier.weight(1f).fillMaxWidth()) { Art() }
        Text("Loading… Please wait!", color = Color.White)
        LinearProgressIndicator(Modifier.fillMaxWidth(0.6f).padding(8.dp), color = Red)
        Text("Unofficial Modified Version", color = Color.Gray, fontSize = 10.sp)
    }
}
