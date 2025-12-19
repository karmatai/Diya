package com.example.dis.activity

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.dis.R
import getGeminiSummary
import kotlinx.coroutines.launch

class ArticleViewerActivity : AppCompatActivity() {
    private val TAG = "ArticleSummarization"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_article_viewer)

        val title = intent.getStringExtra("title") ?: ""
        val author = intent.getStringExtra("author") ?: ""
        val body = intent.getStringExtra("body") ?: ""

        val titleView = findViewById<TextView>(R.id.article_title)
        val authorView = findViewById<TextView>(R.id.article_author)
        val bodyView = findViewById<TextView>(R.id.article_body)
        val summaryView = findViewById<TextView>(R.id.article_summary)
        val summarizeBtn = findViewById<Button>(R.id.summarize_btn)

        titleView.text = title
        authorView.text = author
        bodyView.text = body

        // Initially hide summary view
        summaryView.visibility = View.GONE

        summarizeBtn.setOnClickListener {
            lifecycleScope.launch {
                // Disable button while loading summary (optional)
                lifecycleScope.launch {
                    try {
                        val originalText = bodyView.text.toString()
                        android.util.Log.d(TAG, "Starting summarization for article: ${originalText.take(100)}...") // Log first 100 chars

                        val summary = getGeminiSummary(originalText,"AIzaSyCi_kYoYEqp9knpDcLTr8X-dpfF3DLKnqU")  // your suspend Gemini summarization call

                        android.util.Log.d(TAG, "Summarization successful. Summary: ${summary.take(200)}") // Log first 200 chars
                        summaryView.text = summary
                        summaryView.visibility = View.VISIBLE
                    } catch (e: Exception) {
                        android.util.Log.e(TAG, "Error during summarization", e)
                        summaryView.text = "Error summarizing article: ${e.localizedMessage}"
                        summaryView.visibility = View.VISIBLE
                    }
                }
            }
        }

        findViewById<ImageView>(R.id.back_btn).setOnClickListener {
            finish()
        }

        findViewById<SeekBar>(R.id.font_size_seek).setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                bodyView.textSize = progress.toFloat()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar) {}
            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        findViewById<Button>(R.id.well_grounded_btn).setOnClickListener {
            // Show compliment dialog or feedback
        }
    }

    // Remove this or keep if you want dialog alternative

}
