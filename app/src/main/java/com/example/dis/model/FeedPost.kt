package com.example.dis.model

sealed class FeedPost {
    data class Poem(
        val text: String,
        val author: String,
    ) : FeedPost()
    data class Essay(
        val title: String,
        val contentSlides: List<String>, // Each item is a slide/paragraph
        val author: String,
        val flair: String,
        val referenceUrl: String? = null,
        var embedding: FloatArray? = null
    ) : FeedPost()


}
