package com.hrms.karunadakoteguide.presentation.chat

import com.google.ai.client.generativeai.GenerativeModel
import com.hrms.karunadakoteguide.BuildConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

data class FortInfo(
    val history: String,
    val location: String,
    val timings: String,
    val entryFee: String,
    val tips: String
)

object AIHelper {

    // ✅ Gemini Model
    private val model = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY
    )

    fun cleanText(text: String): String {
        return text
            .replace("**", "")
            .trim()
    }

    // ✅ Main AI function
    fun getAIResponse(
        prompt: String,
        callback: (String) -> Unit
    ) {

        val enhancedPrompt = """
You are a friendly Karnataka travel assistant specialized in forts.

Rules:
- If user asks greetings like "hi", "hello", "how are you" → respond naturally and briefly.
- If user asks about forts or places → respond in structured format.
- Keep response short and conversational
- Be friendly and helpful

When giving fort info, use this format:

History: ...
Location: ...
Timings: ...
Entry Fee: ...
Tips: ...


User message:
$prompt
""".trimIndent()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = model.generateContent(enhancedPrompt)

                CoroutineScope(Dispatchers.Main).launch {
                    callback(response.text ?: "No response from AI")
                }

            } catch (e: Exception) {

                CoroutineScope(Dispatchers.Main).launch {
                    callback("Error: ${e.message}")
                }
            }
        }
    }

    // ✅ Optional: Parser for next UI upgrade
    fun parseFortInfo(text: String): FortInfo {

        val lines = text.lines()

        return FortInfo(
            history = lines.find { it.startsWith("History:") }
                ?.removePrefix("History:")?.trim() ?: "",

            location = lines.find { it.startsWith("Location:") }
                ?.removePrefix("Location:")?.trim() ?: "",

            timings = lines.find { it.startsWith("Timings:") }
                ?.removePrefix("Timings:")?.trim() ?: "",

            entryFee = lines.find { it.startsWith("Entry Fee:") }
                ?.removePrefix("Entry Fee:")?.trim() ?: "",

            tips = lines.find { it.startsWith("Tips:") }
                ?.removePrefix("Tips:")?.trim() ?: ""
        )
    }
}