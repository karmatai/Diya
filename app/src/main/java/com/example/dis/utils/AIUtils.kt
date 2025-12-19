package com.example.dis.utils


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import android.util.Log
import org.json.JSONArray

suspend fun getRelevanceScoreGeminiSimple(prompt: String, apiKey: String): Float {
    val client = OkHttpClient()
    val apiUrl = BuildConfig.GEMINI_API_URL


    val jsonBody = JSONObject().apply {
        put("contents", JSONArray().apply {
            put(JSONObject().apply {
                put("parts", JSONArray().apply {
                    // Simple prompt asking directly for a score
                    put(JSONObject().apply {
                        put("text", prompt)
                    })
                })
            })
        })
    }

    val mediaType = "application/json".toMediaType()
    val body = jsonBody.toString().toRequestBody(mediaType)

    return withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(apiUrl)
                .header("x-goog-api-key", apiKey)
                .header("Content-Type", "application/json")
                .post(body)
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string()

            if (!response.isSuccessful || responseBody == null) {
                return@withContext 0f
            }

            val json = JSONObject(responseBody)
            val candidates = json.getJSONArray("candidates")
            if (candidates.length() > 0) {
                val content = candidates.getJSONObject(0).getJSONObject("content")
                val parts = content.getJSONArray("parts")
                if (parts.length() > 0) {
                    val text = parts.getJSONObject(0).getString("text").trim()
                    text.toFloatOrNull() ?: 0f
                } else { 0f }
            } else { 0f }
        } catch (e: Exception) {
            0f
        }
    }
}

suspend fun findBestExcerpt(
    articleBody: String,
    userContext: String,
    apiKey: String
): String {
    val sentences = articleBody.split(Regex("(?<=[.!?])\\s+"))
    var bestScore = Float.NEGATIVE_INFINITY
    var bestSentence = if (sentences.isNotEmpty()) sentences[0] else ""

    for (sentence in sentences) {
        val prompt = "Rate the relevance score from 0 to 1 of this sentence to user interest \"$userContext\": \"$sentence\""
        val score = getRelevanceScoreGeminiSimple(prompt, apiKey)
        if (score > bestScore) {
            bestScore = score
            bestSentence = sentence
        }
    }

    return bestSentence
}
