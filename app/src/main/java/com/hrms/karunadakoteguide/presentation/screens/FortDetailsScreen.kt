package com.hrms.karunadakoteguide.presentation.screens

import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hrms.karunadakoteguide.data.Fort
import com.hrms.karunadakoteguide.data.Spot
import com.hrms.karunadakoteguide.R
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FortDetailsScreen(
    fort: Fort,
    onBack: () -> Unit,
    onListenClick: () -> Unit,
    onChallenge: () -> Unit,
    onAiGuide: () -> Unit,
    onSpotClick: (Spot) -> Unit
) {

    val context = LocalContext.current

    // 🎨 ROYAL THEME COLORS
    val RoyalBrown = Color(0xFF4E342E)
    val DeepBrown = Color(0xFF3E2723)
    val RoyalGold = Color(0xFFD4AF37)
    val Cream = Color(0xFFFAF3E0)

    // ---------------- AUDIO ----------------
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }

    fun playAudio() {
        if (mediaPlayer == null) {
            val audioRes = when (fort.id) {
                1 -> R.raw.chitradurga_speech
                2 -> R.raw.bidar_speech
                3 -> R.raw.mysore_speech
                4 -> R.raw.bengaluru_speech
                5 -> R.raw.gulbarga_speech
                6 -> R.raw.srirangapatna_speech
                7 -> R.raw.madikeri_speech
                8 -> R.raw.channarayanadurga_speech
                9 -> R.raw.kittur_speech
                10 -> R.raw.mirjan_speech
                else -> null
            }
            audioRes?.let {
                mediaPlayer = MediaPlayer.create(context, it)
            }
        }
        mediaPlayer?.start()
        isPlaying = true
    }

    fun pauseAudio() {
        mediaPlayer?.pause()
        isPlaying = false
    }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            mediaPlayer?.let { player ->
                if (player.duration > 0) {
                    progress =
                        player.currentPosition.toFloat() / player.duration.toFloat()
                }
            }
            delay(500)
        }
    }

    DisposableEffect(Unit) {
        onDispose { mediaPlayer?.release() }
    }

    // ---------------- UI ----------------
    Scaffold(
        containerColor = Cream,

        // 👑 ROYAL TOP BAR (Back Arrow Fixed Here)
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        fort.name,
                        color = RoyalGold,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = RoyalGold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepBrown
                )
            )
        },

        // 👑 ROYAL BOTTOM BAR
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DeepBrown)
                    .navigationBarsPadding()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                BottomItem(Icons.Default.Map, "Map", RoyalGold) {
                    val uri = Uri.parse(
                        "geo:${fort.latitude},${fort.longitude}?q=${fort.latitude},${fort.longitude}(${fort.name})"
                    )
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    intent.setPackage("com.google.android.apps.maps")
                    context.startActivity(intent)
                }

                BottomItem(Icons.Default.VolumeUp, "Listen", RoyalGold) {
                    onListenClick()
                }

                BottomItem(Icons.Default.EmojiEvents, "Challenge", RoyalGold) {
                    onChallenge()
                }

                BottomItem(Icons.Default.SmartToy, "AI", RoyalGold) {
                    onAiGuide()
                }
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            item {

                Image(
                    painter = painterResource(id = fort.imageRes),
                    contentDescription = fort.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(20.dp)) {

                    Spacer(Modifier.height(10.dp))

                    Text(
                        text = fort.description,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )

                    Spacer(Modifier.height(20.dp))

                    Text(
                        text = "Must Visit Spots",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBrown
                    )
                }
            }

            items(fort.mustVisitSpots) { spot ->
                SpotItem(spot, RoyalBrown, RoyalGold) {
                    onSpotClick(spot)
                }
            }

            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun BottomItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(icon, contentDescription = null, tint = tint)
        Text(label, fontSize = 10.sp, color = tint)
    }
}

@Composable
fun SpotItem(
    spot: Spot,
    textColor: Color,
    iconColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Default.Place,
                contentDescription = null,
                tint = iconColor
            )

            Spacer(Modifier.width(12.dp))

            Text(
                text = spot.name,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
                color = textColor
            )

            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = iconColor
            )
        }
    }
}