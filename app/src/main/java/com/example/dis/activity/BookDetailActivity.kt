package com.example.dis.activity

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.dis.R

class BookDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        val ratingBar = findViewById<RatingBar>(R.id.book_rating_bar)
        val rating = intent.getFloatExtra("rating", 4.0f)
        ratingBar.rating = rating
        findViewById<TextView>(R.id.book_rating).text = rating.toString()

        findViewById<ImageView>(R.id.book_cover).setImageResource(
            intent.getIntExtra("coverRes", R.drawable.default_cover)
        )
        findViewById<TextView>(R.id.book_title).text = intent.getStringExtra("title")
        findViewById<TextView>(R.id.book_author).text = intent.getStringExtra("author")
        findViewById<TextView>(R.id.book_author_bio).text = intent.getStringExtra("authorBio")
        findViewById<TextView>(R.id.book_overview).text = intent.getStringExtra("overview")

        findViewById<ImageView>(R.id.back_arrow).setOnClickListener {
            finish()
        }
    }
}
