package com.hrms.karunadakoteguide.data

import com.hrms.karunadakoteguide.R
object AppData {

    val forts = listOf(

        Fort(
            id = 1,
            name = "Chitradurga Fort",
            location = "Chitradurga",
            description = "Chitradurga Fort is one of the most famous and well-fortified hill forts in Karnataka. Built over several centuries, it is known for its massive stone walls, strategic defense system, and historical significance. The fort is especially famous for the brave story of Onake Obavva, who defended the fort against enemies. Today, it stands as a symbol of strength, history, and architectural brilliance.",
            mustVisitSpots = listOf(
                Spot(1, "Main Gate"),
                Spot(2, "Onake Obavva Kindi")
            ),
            imageRes = R.drawable.chitradurga_fort,
            14.2152,
            76.3953,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Chitradurga Fort is located in which district?",
                    options = listOf(
                        "Mysuru",
                        "Chitradurga",
                        "Belagavi",
                        "Bengaluru"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Who is associated with the history of Chitradurga Fort?",
                    options = listOf(
                        "Hyder Ali",
                        "Madakari Nayaka",
                        "Krishnadevaraya",
                        "Aurangzeb"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Chitradurga Fort is famous for what feature?",
                    options = listOf(
                        "Sea view",
                        "Underground tunnels",
                        "Stone fortifications",
                        "Gold mines"
                    ),
                    correctAnswerIndex = 2
                ),

                QuizQuestion(
                    question = "Chitradurga Fort was mainly built during which rule?",
                    options = listOf(
                        "Vijayanagara Empire",
                        "British Rule",
                        "Mughal Empire",
                        "Chola Dynasty"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "How is Chitradurga Fort commonly known?",
                    options = listOf(
                        "The Sea Fort",
                        "The Hill Fort",
                        "The Stone Fortress",
                        "The River Fort"
                    ),
                    correctAnswerIndex = 2
                )

            )
        ),

        Fort(
            id = 2,
            name = "Bidar Fort",
            location = "Bidar",
            description = "Bidar Fort is a historic 15th-century fort located in Bidar, Karnataka. Built by the Bahmani rulers, it is known for its strong architecture, massive stone walls, and beautiful Persian-style design. The fort played an important role in South Indian history and is famous for its palaces, mosques, and water structures inside the complex.",
            mustVisitSpots = listOf(
                Spot(1, "Gumbad Gate"),
                Spot(2, "Royal Enclosure")
            ) ,
            imageRes = R.drawable.bidar_fort,
            17.9133,
            77.5218,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Bidar Fort is located in which district of Karnataka?",
                    options = listOf(
                        "Kalaburagi",
                        "Bidar",
                        "Belagavi",
                        "Mysuru"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Bidar Fort was mainly developed by which dynasty?",
                    options = listOf(
                        "Chola Dynasty",
                        "Bahmani Sultanate",
                        "Vijayanagara Empire",
                        "Maurya Empire"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Bidar Fort is famous for which architectural style?",
                    options = listOf(
                        "Dravidian Style",
                        "Bahmani Architecture",
                        "Gothic Style",
                        "Modern Style"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Which structure inside Bidar Fort is famous for its unique acoustics?",
                    options = listOf(
                        "Rangin Mahal",
                        "Taj Mahal",
                        "Gol Gumbaz",
                        "Jama Masjid"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Bidar Fort is known for its:",
                    options = listOf(
                        "Sea view location",
                        "Hilltop location and strong defense walls",
                        "Desert surroundings",
                        "River island location"
                    ),
                    correctAnswerIndex = 1
                )

            )
        ),

        Fort(
            id = 3,
            name = "Mysore Palace Fort Area",
            location = "Mysore",
            description = "Mysore Palace (Amba Vilas Palace) is a famous royal palace located in Mysuru, Karnataka. It was the residence of the Wadiyar dynasty and is one of the most beautiful palaces in India. Known for its grand architecture, golden throne, and stunning lighting during festivals, the palace reflects rich history and royal heritage. It is one of the top tourist attractions in Karnataka.",
            mustVisitSpots = listOf(
                Spot(1, "Durbar Hall"),
                Spot(2, "Amba Vilas")
            ),
            imageRes = R.drawable.mysore_palace_fort,
            12.3052,
            76.6552,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Mysore Palace is located in which city?",
                    options = listOf(
                        "Bengaluru",
                        "Mysuru",
                        "Hubballi",
                        "Mangaluru"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Who was the royal family that ruled Mysore Palace?",
                    options = listOf(
                        "Wodeyar Dynasty",
                        "Bahmani Dynasty",
                        "Chola Dynasty",
                        "Maurya Dynasty"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Mysore Palace is also known as:",
                    options = listOf(
                        "Amba Vilas Palace",
                        "Gol Gumbaz",
                        "Lalbagh Palace",
                        "Raj Mahal"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Which festival is famous for lighting up Mysore Palace?",
                    options = listOf(
                        "Diwali",
                        "Holi",
                        "Dasara",
                        "Ugadi"
                    ),
                    correctAnswerIndex = 2
                ),

                QuizQuestion(
                    question = "The architecture of Mysore Palace mainly belongs to which style?",
                    options = listOf(
                        "Gothic Style",
                        "Indo-Saracenic Style",
                        "Dravidian Style",
                        "Modern Style"
                    ),
                    correctAnswerIndex = 1
                )

            )
        ),

        Fort(
            id = 4,
            name = "Bangalore Fort",
            location = "Bengaluru",
            description = "Bangalore Fort is a historic fort built in the 16th century by Kempegowda I, the founder of Bengaluru. Originally made of mud and later rebuilt in stone by Hyder Ali, it is an important monument in the city’s history. Today, parts of the fort remain, including the famous Delhi Gate, representing Bangalore’s rich heritage.",
            mustVisitSpots = listOf(
                Spot(1, "Old Gate"),
                Spot(2, "Tipu Sultan Memorial Area")
            ),
            imageRes = R.drawable.bangalore_fort,
            12.9634,
            77.5855,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Bengaluru Fort was originally built by which ruler?",
                    options = listOf(
                        "Kempegowda I",
                        "Tipu Sultan",
                        "Hyder Ali",
                        "Krishnadevaraya"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "In which century was Bengaluru Fort first constructed?",
                    options = listOf(
                        "15th Century",
                        "17th Century",
                        "19th Century",
                        "12th Century"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Which ruler later strengthened Bengaluru Fort?",
                    options = listOf(
                        "British",
                        "Hyder Ali",
                        "Cholas",
                        "Mauryas"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "What type of structure was Bengaluru Fort mainly?",
                    options = listOf(
                        "Hill Fort",
                        "Sea Fort",
                        "Wooden Palace",
                        "Stone Fort"
                    ),
                    correctAnswerIndex = 3
                ),

                QuizQuestion(
                    question = "Where is Bengaluru Fort located?",
                    options = listOf(
                        "Mysuru",
                        "Belagavi",
                        "Bengaluru",
                        "Bidar"
                    ),
                    correctAnswerIndex = 2
                )

            )
        ),

        Fort(
            id = 5,
            name = "Gulbarga Fort",
            location = "Kalaburagi",
            description = "Gulbarga Fort (located in Kalaburagi, Karnataka) was built by the Bahmani Sultanate in the 14th century. It is known for its massive walls, deep moat, and strong defensive architecture. The fort also contains a beautiful Jama Masjid inside its complex, making it an important historical and architectural landmark in Karnataka.",
            mustVisitSpots = listOf(
                Spot(1, "Jama Masjid"),
                Spot(2, "Fort Walls")
            ),
            imageRes = R.drawable.gulbarga_fort,
            17.3297,
            76.8343,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Gulbarga Fort is located in which district?",
                    options = listOf(
                        "Bidar",
                        "Kalaburagi",
                        "Mysuru",
                        "Belagavi"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Gulbarga Fort was built by which dynasty?",
                    options = listOf(
                        "Bahmani Sultanate",
                        "Wodeyar Dynasty",
                        "Chola Dynasty",
                        "Maurya Empire"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Which famous structure is inside Gulbarga Fort?",
                    options = listOf(
                        "Jama Masjid",
                        "Lotus Temple",
                        "Gol Gumbaz",
                        "Mysore Palace"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Gulbarga Fort is known for its:",
                    options = listOf(
                        "Underground river system",
                        "Strong defensive walls and moat",
                        "Sea view",
                        "Wooden structures"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Gulbarga Fort was later ruled by which empire after Bahmanis?",
                    options = listOf(
                        "Vijayanagara Empire",
                        "British Empire",
                        "Chalukya Dynasty",
                        "Maratha Empire"
                    ),
                    correctAnswerIndex = 0
                )

            )
        ),

        Fort(
            id = 6,
            name = "Srirangapatna Fort",
            location = "Mandya",
            description = "Srirangapatna Fort is a historic fort located in Srirangapatna, Karnataka, built and strengthened by Hyder Ali and Tipu Sultan in the 18th century. It is famous for its strong stone walls, strategic location surrounded by the Kaveri River, and its important role in the battles against the British. The fort is a key symbol of Karnataka’s rich history and bravery.",
            mustVisitSpots = listOf(
                Spot(1, "Ranganathaswamy Temple"),
                Spot(2, "Daria Daulat Bagh")
            ),
            imageRes = R.drawable.srirangapatna_fort,
            12.4153,
            76.6977,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Srirangapatna Fort is located in which district?",
                    options = listOf(
                        "Mysuru",
                        "Mandya",
                        "Bengaluru",
                        "Kodagu"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Srirangapatna Fort is associated with which ruler?",
                    options = listOf(
                        "Tipu Sultan",
                        "Kempegowda",
                        "Krishnadevaraya",
                        "Hyder Ali"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Which river surrounds Srirangapatna Fort?",
                    options = listOf(
                        "Krishna",
                        "Tungabhadra",
                        "Kaveri",
                        "Sharavathi"
                    ),
                    correctAnswerIndex = 2
                ),

                QuizQuestion(
                    question = "Srirangapatna was the capital of:",
                    options = listOf(
                        "Vijayanagara Empire",
                        "Mysore Kingdom",
                        "Bahmani Sultanate",
                        "Chola Dynasty"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "The famous battle of 1799 is known as:",
                    options = listOf(
                        "Battle of Panipat",
                        "Battle of Plassey",
                        "Fourth Anglo-Mysore War",
                        "Battle of Talikota"
                    ),
                    correctAnswerIndex = 2
                )
            )
        ),

        Fort(
            id = 7,
            name = "Madikeri Fort",
            location = "Coorg",
            description = "Madikeri Fort is a historic fort located in Madikeri, Coorg (Kodagu), Karnataka. It was originally built in the 17th century and later renovated by Tipu Sultan. The fort is known for its strong stone walls, beautiful views, and the presence of a museum, church, and temple inside the complex. It is an important landmark representing the history of Kodagu.",
            mustVisitSpots = listOf(
                Spot(1, "Church Museum"),
                Spot(2, "View Point")
            ),
            imageRes = R.drawable.madikeri_fort,
            12.4206,
            75.7390,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Madikeri Fort is located in which district?",
                    options = listOf(
                        "Kodagu",
                        "Mysuru",
                        "Chitradurga",
                        "Bidar"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Who originally built Madikeri Fort?",
                    options = listOf(
                        "Mudduraja",
                        "Tipu Sultan",
                        "Hyder Ali",
                        "British"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Which structure is inside Madikeri Fort?",
                    options = listOf(
                        "Church",
                        "Temple",
                        "Mosque",
                        "All of the above"
                    ),
                    correctAnswerIndex = 3
                ),

                QuizQuestion(
                    question = "Madikeri Fort is also known as:",
                    options = listOf(
                        "Mercara Fort",
                        "Stone Palace",
                        "Hill Palace",
                        "Sea Fort"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Madikeri Fort is located in which type of area?",
                    options = listOf(
                        "Coastal area",
                        "Desert",
                        "Hill station",
                        "Island"
                    ),
                    correctAnswerIndex = 2
                )
            )
        ),

        Fort(
            id = 8,
            name = "Kittur Fort",
            location = "Belagavi",
            description = "Kittur Fort is a historic fort located in Kittur, Karnataka, known for its association with the brave queen Rani Chennamma. Built in the 17th century, the fort became famous for her resistance against the British in 1824. Though much of it is now in ruins, it remains a powerful symbol of courage and India’s early fight for independence.",
            mustVisitSpots = listOf(
                Spot(1, "Palace Ruins"),
                Spot(2, "Battle Ground")
            ),
            imageRes = R.drawable.kittur_fort,
            15.5920,
            74.7674,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Kittur Fort is located in which district?",
                    options = listOf(
                        "Belagavi",
                        "Mysuru",
                        "Bidar",
                        "Kodagu"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Kittur Fort is famous for which freedom fighter?",
                    options = listOf(
                        "Rani Chennamma",
                        "Rani Lakshmi Bai",
                        "Kittur Rani",
                        "Both A and C"
                    ),
                    correctAnswerIndex = 3
                ),

                QuizQuestion(
                    question = "The Kittur Rebellion happened in which year?",
                    options = listOf(
                        "1824",
                        "1857",
                        "1799",
                        "1947"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Kittur Fort was against which rule?",
                    options = listOf(
                        "British Rule",
                        "Mughal Rule",
                        "Vijayanagara Rule",
                        "Chola Rule"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Kittur Fort is historically important for:",
                    options = listOf(
                        "Sea trade",
                        "Freedom struggle",
                        "Mining",
                        "Temple architecture only"
                    ),
                    correctAnswerIndex = 1
                )
            )
        ),

        Fort(
            id = 9,
            name = "Mirjan Fort",
            location = "Uttara Kannada",
            description = "Mirjan Fort is a historic fort located near Gokarna, Karnataka, built in the 16th century. It is known for its strong laterite stone walls, secret passages, and beautiful surroundings near the Aghanashini River. The fort was used for defense and trade during different rulers and is now a popular tourist attraction.",
            mustVisitSpots = listOf(
                Spot(1, "Secret Passages"),
                Spot(2, "Watch Towers")
            ),
            imageRes = R.drawable.mirjan_fort,
            14.5539,
            74.3167,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Mirjan Fort is located in which district?",
                    options = listOf(
                        "Uttara Kannada",
                        "Mysuru",
                        "Bidar",
                        "Tumakuru"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Mirjan Fort was built mainly for:",
                    options = listOf(
                        "Sea defense and trade control",
                        "Royal palace",
                        "Temple worship",
                        "Hill trekking"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Mirjan Fort is located near which river?",
                    options = listOf(
                        "Sharavathi",
                        "Aghanashini",
                        "Kaveri",
                        "Krishna"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Mirjan Fort is close to which coastline?",
                    options = listOf(
                        "East Coast",
                        "West Coast",
                        "North Coast",
                        "Island Coast"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Mirjan Fort is known for:",
                    options = listOf(
                        "Strong stone walls",
                        "Modern buildings",
                        "Glass towers",
                        "Underground city"
                    ),
                    correctAnswerIndex = 0
                )
            )
        ),

        Fort(
            id = 10,
            name = "Gol Gumbaz",
            location = "Vijayapura",
            description = "Gol Gumbaz is a famous mausoleum located in Vijayapura, Karnataka, built in the 17th century by Mohammed Adil Shah. It is known for its massive dome, one of the largest in the world, and its unique whispering gallery where even the smallest sound echoes clearly. It is one of the most important architectural landmarks in Karnataka.",
            mustVisitSpots = listOf(
                Spot(1, "Whispering Gallery"),
                Spot(2, "Main Dome"),
                Spot(3, "Museum Area")
            ),
            imageRes = R.drawable.gol_gumbaz_fort,
            latitude = 16.8302,
            longitude = 75.7100,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Gol Gumbaz is located in which city?",
                    options = listOf(
                        "Bijapur (Vijayapura)",
                        "Mysuru",
                        "Belagavi",
                        "Bidar"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Gol Gumbaz was built by which ruler?",
                    options = listOf(
                        "Adil Shah II",
                        "Tipu Sultan",
                        "Krishnadevaraya",
                        "Hyder Ali"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Gol Gumbaz is famous for its:",
                    options = listOf(
                        "Largest dome in India",
                        "Tallest tower",
                        "Sea view",
                        "Underground tunnel"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "The whispering gallery is located in:",
                    options = listOf(
                        "Mysore Palace",
                        "Gol Gumbaz",
                        "Bidar Fort",
                        "Kittur Fort"
                    ),
                    correctAnswerIndex = 1
                ),

                QuizQuestion(
                    question = "Gol Gumbaz is a:",
                    options = listOf(
                        "Temple",
                        "Fort",
                        "Mausoleum",
                        "Palace"
                    ),
                    correctAnswerIndex = 2
                )
            )
        ),

        Fort(
            id = 11,
            name = "Manjarabad Fort",
            location = "Hassan",
            description = "Manjarabad Fort is a unique star-shaped fort located near Sakleshpur, Karnataka. It was built in 1792 by Tipu Sultan to strengthen the region’s defense during battles. The fort is famous for its special design, strong stone structure, and beautiful views of the Western Ghats. It is one of the most popular historical attractions in the area.",
            mustVisitSpots = listOf(
                Spot(1, "Star-Shaped Structure"),
                Spot(2, "Hilltop Viewpoint"),
                Spot(3, "Fort Walls")
            ),
            imageRes = R.drawable.manjarabad_fort,
            latitude = 12.9996,
            longitude = 75.7195,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Manjarabad Fort is located in which district?",
                    options = listOf(
                        "Hassan",
                        "Mysuru",
                        "Bidar",
                        "Belagavi"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Manjarabad Fort was built by which ruler?",
                    options = listOf(
                        "Tipu Sultan",
                        "Hyder Ali",
                        "Krishnadevaraya",
                        "British"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Manjarabad Fort is famous for its:",
                    options = listOf(
                        "Star-shaped design",
                        "Circular dome",
                        "Sea walls",
                        "Glass architecture"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Manjarabad Fort was built in which century?",
                    options = listOf(
                        "18th Century",
                        "15th Century",
                        "20th Century",
                        "12th Century"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Manjarabad Fort is located in a:",
                    options = listOf(
                        "Hill area",
                        "Desert",
                        "Island",
                        "Coastal city"
                    ),
                    correctAnswerIndex = 0
                )
            )
        ),

        Fort(
            id = 12,
            name = "Bankapura Fort",
            location = "Haveri",
            description = "Bankapura Fort is a historic fort located in Bankapura, Haveri district, Karnataka. It was originally built in the 12th century and later strengthened by different rulers, including the Vijayanagara Empire and Tipu Sultan. The fort is known for its strong stone walls and historical importance in Karnataka’s heritage.",
            mustVisitSpots = listOf(
                Spot(1, "Fort Walls"),
                Spot(2, "Ancient Temples"),
                Spot(3, "Main Gate")
            ),
            imageRes = R.drawable.bankapura_fort,
            latitude = 14.9320,
            longitude = 75.3010,
            quizQuestions = listOf(

                QuizQuestion(
                    question = "Bankapura Fort is located in which district?",
                    options = listOf(
                        "Haveri",
                        "Mysuru",
                        "Bidar",
                        "Kalaburagi"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Bankapura Fort was historically ruled by:",
                    options = listOf(
                        "Chalukyas",
                        "British",
                        "Mughal Empire",
                        "Wodeyars"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Bankapura Fort is known for:",
                    options = listOf(
                        "Temple structures inside",
                        "Sea view",
                        "Modern buildings",
                        "Underground tunnels"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Bankapura Fort was important for:",
                    options = listOf(
                        "Military defense",
                        "Tourism only",
                        "Fishing",
                        "Trade ports"
                    ),
                    correctAnswerIndex = 0
                ),

                QuizQuestion(
                    question = "Bankapura Fort belongs to which type of fort?",
                    options = listOf(
                        "Hill Fort",
                        "Sea Fort",
                        "Wooden Fort",
                        "Floating Fort"
                    ),
                    correctAnswerIndex = 0
                )
            )
        )
    )
}