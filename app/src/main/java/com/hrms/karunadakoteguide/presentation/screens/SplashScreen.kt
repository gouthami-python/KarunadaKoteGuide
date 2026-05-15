package com.hrms.karunadakoteguide.presentation.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hrms.karunadakoteguide.ui.theme.Brown800
import com.hrms.karunadakoteguide.ui.theme.Brown900
import com.hrms.karunadakoteguide.ui.theme.Cream
import com.hrms.karunadakoteguide.ui.theme.DarkBrown
import com.hrms.karunadakoteguide.ui.theme.Gold
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onEnter: () -> Unit) {

    var visible by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(1200),
        label = "alpha"
    )

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.8f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy
        ),
        label = "scale"
    )

    LaunchedEffect(Unit) {

        delay(900)

        visible = true

        delay(3000)

        onEnter()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DarkBrown,
                        Brown900,
                        Brown800
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        // Top Decorative Circle
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(0.1f)
                .background(
                    Gold,
                    shape = RoundedCornerShape(150.dp)
                )
                .align(Alignment.TopEnd)
                .offset(x = 60.dp, y = (-60).dp)
        )

        // Bottom Decorative Circle
        Box(
            modifier = Modifier
                .size(200.dp)
                .alpha(0.08f)
                .background(
                    Gold,
                    shape = RoundedCornerShape(100.dp)
                )
                .align(Alignment.BottomStart)
                .offset(x = (-40).dp, y = 40.dp)
        )

        Column(
            modifier = Modifier
                .alpha(alpha)
                .scale(scale)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Fort Icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        Gold.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(50.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.AccountBalance,
                    contentDescription = null,
                    tint = Gold,
                    modifier = Modifier.size(56.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Decorative Line
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(2.dp)
                    .background(
                        Gold.copy(alpha = 0.5f)
                    )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "KOTE",
                fontSize = 52.sp,
                fontWeight = FontWeight.Bold,
                color = Gold,
                letterSpacing = 8.sp
            )

            Text(
                text = "GUIDE",
                fontSize = 36.sp,
                fontWeight = FontWeight.Light,
                color = Cream,
                letterSpacing = 12.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(2.dp)
                    .background(
                        Gold.copy(alpha = 0.5f)
                    )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Explore. Listen. Discover",
                fontSize = 16.sp,
                color = Cream.copy(alpha = 0.85f),
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Karnataka's Heritage",
                fontSize = 16.sp,
                color = Cream.copy(alpha = 0.85f),
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )
        }
    }
}