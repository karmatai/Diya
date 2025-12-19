import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import com.example.dis.BuildConfig

private const val TAG = "ArticleSummarization"

suspend fun getGeminiSummary(articleText: String, apiKey: String): String {
    val client = OkHttpClient()
    val apiUrl = BuildConfig.GEMINI_API_URL


    val jsonBody = JSONObject().apply {
        put("contents", JSONArray().apply {
            put(JSONObject().apply {
                put("parts", JSONArray().apply {
                    put(JSONObject().apply {
                        put("text", "Summarize this article in ten words:\n\n$articleText")
                    })
                })
            })
        })
    }

    val mediaType = "application/json".toMediaType()
    val body = jsonBody.toString().toRequestBody(mediaType)

    val request = Request.Builder()
        .url(apiUrl)
        .header("x-goog-api-key", apiKey)
        .header("Content-Type", "application/json")
        .post(body)
        .build()

    return withContext(Dispatchers.IO) {
        try {
            val response = client.newCall(request).execute()
            val responseBody = response.body?.string()

            Log.d(TAG, "Gemini API response code: ${response.code}")
            Log.d(TAG, "Gemini API raw response body: $responseBody")

            if (!response.isSuccessful || responseBody == null) {
                return@withContext "Error summarizing article: ${response.message}"
            }

            val json = JSONObject(responseBody)
            val candidates = json.getJSONArray("candidates")
            if (candidates.length() > 0) {
                val content = candidates.getJSONObject(0).getJSONObject("content")
                val parts = content.getJSONArray("parts")
                if (parts.length() > 0) {
                    parts.getJSONObject(0).getString("text")
                } else {
                    "No summary generated."
                }
            } else {
                "No summary generated."
            }

        } catch (e: Exception) {
            Log.e(TAG, "Error during summarization", e)
            "Error summarizing article: ${e.localizedMessage}"
        }
    }
}
