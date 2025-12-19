package com.example.dis.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import com.example.dis.activity.BookDetailActivity


data class LibraryBook(
    val coverRes: Int,        // Drawable resource id
    val title: String,
    val author: String,
    val rating: Float,
    val authorBio: String,
    val overview: String,

// Optional click callback for each book
)

class LibraryAdapter(private val books: List<LibraryBook>) :
    RecyclerView.Adapter<LibraryAdapter.BookHolder>() {

    inner class BookHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cover: ImageView = view.findViewById(R.id.book_cover)
        val title: TextView = view.findViewById(R.id.book_title)
        val author: TextView = view.findViewById(R.id.book_author)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_library_books, parent, false)
        return BookHolder(view)
    }

    override fun getItemCount(): Int = books.size

    override fun onBindViewHolder(holder: BookHolder, position: Int) {
        val book = books[position]
        holder.cover.setImageResource(book.coverRes)
        holder.title.text = book.title
        holder.author.text = book.author


        // If there's a click listener, attach it
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, BookDetailActivity::class.java)
            intent.putExtra("coverRes", book.coverRes)
            intent.putExtra("title", book.title)
            intent.putExtra("author", book.author)
            intent.putExtra("rating", book.rating)
            intent.putExtra("authorBio", book.authorBio)
            intent.putExtra("overview", book.overview)
            holder.itemView.context.startActivity(intent)
        }
    }


}
