package com.hrms.karunadakoteguide.presentation.screens

import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hrms.karunadakoteguide.data.Fort
import kotlinx.coroutines.delay
import com.hrms.karunadakoteguide.R

@Composable
fun AudioPlayerScreen(
    fort: Fort,
    onBack: () -> Unit
) {

    val context = LocalContext.current

    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }

    // Play Function
    fun playAudio() {

        if (mediaPlayer == null) {

            val audioRes = when (fort.id) {
                1 ->R.raw.chitradurga_speech
                2 -> R.raw.bidar_speech
                3 -> R.raw.mysore_speech
                4 -> R.raw.bengaluru_speech
                5 -> R.raw.gulbarga_speech
                6 -> R.raw.srirangapatna_speech
                7 -> R.raw.madikeri_speech
                8 -> R.raw.channarayanadurga_speech
                9 -> R.raw.kittur_speech
                10 -> R.raw.mirjan_speech
                11 -> R.raw.golgumbaz_speech
                12 -> R.raw.manjarabad_speech
                13 -> R.raw.bankapura_speech
                else -> null
            }

            if (audioRes != null) {
                mediaPlayer = MediaPlayer.create(context, audioRes)
            }
        }

        mediaPlayer?.start()
        isPlaying = true
    }

    // Pause Function
    fun pauseAudio() {
        mediaPlayer?.pause()
        isPlaying = false
    }

    // Progress Update
    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            mediaPlayer?.let { player ->
                if (player.duration > 0) {
                    progress =
                        player.currentPosition.toFloat() /
                                player.duration.toFloat()
                }
            }
            delay(500)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF5D4037),
                        Color(0xFF3E2723)
                    )
                )
            )
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))
        // Top Bar
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = null,
                    tint = Color(0xFFFFD700)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Audio Guide",
                color = Color(0xFFF5F5DC),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Curved Image
        Image(
            painter = painterResource(id = fort.imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Title
        Text(
            text = fort.name,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD4AF37)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Description
        Text(
            text = fort.description,
            color = Color(0xFFF5F5DC),
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Progress Bar
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFFD700),
            trackColor = Color(0xFF6D4C41)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Play / Pause Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            // Play
            IconButton(
                onClick = { playAudio() },
                modifier = Modifier
                    .size(75.dp)
                    .background(Color(0xFFD4AF37), CircleShape)
            ) {
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = Color(0xFF3E2723),
                    modifier = Modifier.size(35.dp)
                )
            }

            Spacer(modifier = Modifier.width(30.dp))

            // Pause
            IconButton(
                onClick = { pauseAudio() },
                modifier = Modifier
                    .size(75.dp)
                    .background(Color(0xFFD4AF37), CircleShape)
            ) {
                Icon(
                    Icons.Default.Pause,
                    contentDescription = null,
                    tint = Color(0xFF3E2723),
                    modifier = Modifier.size(35.dp)
                )
            }
        }
    }
}