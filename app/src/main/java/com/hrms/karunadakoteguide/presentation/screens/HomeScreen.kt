package com.hrms.karunadakoteguide.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import com.hrms.karunadakoteguide.data.AppData
import com.hrms.karunadakoteguide.data.Fort

@Composable
fun HomeScreen(
    onFortClick: (Fort) -> Unit,
) {

    var searchText by remember { mutableStateOf("") }

    val DeepBrown = Color(0xFF3E2723)
    val RoyalBrown = Color(0xFF4E342E)
    val RoyalGold = Color(0xFFD4AF37)

    val filteredForts = AppData.forts.filter {
        it.name.contains(searchText, ignoreCase = true) ||
                it.location.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        containerColor = DeepBrown
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // 🔥 CLEAN HEADER (No Icons)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DeepBrown)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Kote Guide",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalGold
                )
            }

            // 🔍 SEARCH BAR
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                placeholder = { Text("Search Forts...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(30.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RoyalGold,
                    unfocusedBorderColor = Color.Gray,
                    focusedContainerColor = Color.White.copy(alpha = 0.9f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.9f)
                ),
                singleLine = true
            )

            // 🏰 FORT LIST
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 100.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                items(filteredForts) { fort ->
                    FortCard(
                        fort = fort,
                        onClick = { onFortClick(fort) },
                        royalBrown = RoyalBrown,
                        royalGold = RoyalGold
                    )
                }
            }
        }
    }
}

@Composable
fun FortCard(
    fort: Fort,
    onClick: () -> Unit,
    royalBrown: Color,
    royalGold: Color
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f) // ✨ Transparent Shine
        ),
        border = BorderStroke(
            1.dp,
            Color.White.copy(alpha = 0.25f) // ✨ Glow Border
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column {

            Image(
                painter = painterResource(id = fort.imageRes),
                contentDescription = fort.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = fort.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = royalGold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = fort.location,
                    fontSize = 16.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = royalGold,
                        contentColor = royalBrown
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text("Explore", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}