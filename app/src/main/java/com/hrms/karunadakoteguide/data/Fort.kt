package com.hrms.karunadakoteguide.data

class Fort (
    val id: Int,

    val name: String,

    val location: String,

    val description: String,

    val mustVisitSpots: List<Spot>,

    val imageRes: Int,

    val latitude: Double,

    val longitude: Double,

    val quizQuestions: List<QuizQuestion>
)