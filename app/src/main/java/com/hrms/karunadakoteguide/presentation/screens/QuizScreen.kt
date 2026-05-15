package com.hrms.karunadakoteguide.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hrms.karunadakoteguide.data.AppData
import com.hrms.karunadakoteguide.ui.theme.Brown900

@Composable
fun QuizScreen(
    fortId: Int,
    onBack: () -> Unit
) {

    val fort = AppData.forts.firstOrNull { it.id == fortId }

    if (fort == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Fort not found")
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = onBack) {
                Text("Back")
            }
        }
        return
    }

    val questions = remember {
        fort.quizQuestions.shuffled().take(5)
    }

    var currentIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    var showResult by remember { mutableStateOf(false) }

    // Colors
    val Brown = Color(0xFF6D4C41)
    val Gold = Color(0xFFD4AF37)
    val Cream = Color(0xFFFAF3E0)
    val LightGold = Color(0xFFFFF3C4)

    if (questions.isEmpty()) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("No Quiz Available")
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = onBack) {
                Text("Back")
            }
        }

    } else {

        if (showResult) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Quiz Completed!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Brown
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Score",
                    fontSize = 18.sp
                )

                Text(
                    text = "$score / ${questions.size}",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold
                )

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = {
                        currentIndex = 0
                        score = 0
                        selectedIndex = null
                        showResult = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Brown)
                ) {
                    Text("Restart", color = Color.White)
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(onClick = onBack) {
                    Text("Back")
                }
            }

        } else {

            val question = questions[currentIndex]

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // 🔙 Back Button
                item {
                    Spacer(modifier = Modifier.height(28.dp))
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.background(
                            Brown900.copy(alpha = 0.6f),
                            CircleShape
                        )
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = com.hrms.karunadakoteguide.ui.theme.Cream
                        )
                    }
                }

                // 📊 Progress Bar
                item {
                    Spacer(modifier = Modifier.height(25.dp))
                    LinearProgressIndicator(
                        progress = (currentIndex + 1).toFloat() / questions.size,
                        modifier = Modifier.fillMaxWidth(),
                        color = Gold,
                        trackColor = LightGold
                    )
                }

                // 📝 Question Card
                item {
                    Spacer(modifier = Modifier.height(15.dp))
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Brown),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = question.question,
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(16.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // 🔘 Options
                itemsIndexed(question.options) { index, option ->

                    val isSelected = selectedIndex == index

                    Button(
                        onClick = { selectedIndex = index },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) Gold else Color.White,
                            contentColor = if (isSelected) Color.Black else Brown
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(option)
                    }
                }

                // ⏭ Next Button
                item {

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {

                            if (selectedIndex == question.correctAnswerIndex) {
                                score++
                            }

                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                                selectedIndex = null
                            } else {
                                showResult = true
                            }

                        },
                        enabled = selectedIndex != null,
                        colors = ButtonDefaults.buttonColors(containerColor = Brown),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Next", color = Color.White)
                    }
                }
            }
        }
    }
}