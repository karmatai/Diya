package com.example.dis.adapter

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import com.example.dis.activity.ArticleViewerActivity
import com.example.dis.model.FeedPost
import com.example.dis.utils.findBestExcerpt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FeedAdapter(
    private val items: List<FeedPost>,
    private val userInterest: String
) : RecyclerView.Adapter<FeedAdapter.EssayViewHolder>() {

    private val kindleStates = BooleanArray(items.size)
    private val savedStates = BooleanArray(items.size)
    private val compliments = arrayOf("Well Grounded", "Informative", "Insightful", "Thoughtful")

    inner class EssayViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val authorText: TextView = view.findViewById(R.id.post_author)
        val flairText: TextView = view.findViewById(R.id.flair_btn)
        val kindleButton: TextView = view.findViewById(R.id.kindle_btn)
        val titleText: TextView = view.findViewById(R.id.post_title)
        val excerptText: TextView = view.findViewById(R.id.ai_excerpt)
        val readMoreBtn: TextView = view.findViewById(R.id.read_more_btn)
        val saveBtn: ImageView = view.findViewById(R.id.save_btn)
        val complimentBtn: Button = view.findViewById(R.id.compliment_btn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EssayViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_essay, parent, false)
        return EssayViewHolder(view)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: EssayViewHolder, position: Int) {
        val post = items[position] as FeedPost.Essay
        holder.authorText.text = post.author
        holder.flairText.text = post.flair
        holder.titleText.text = post.title

        holder.kindleButton.text = if (kindleStates[position]) "Kindled" else "Kindle +"
        holder.kindleButton.setOnClickListener {
            kindleStates[position] = !kindleStates[position]
            holder.kindleButton.text = if (kindleStates[position]) "Kindled" else "Kindle +"
        }

        holder.saveBtn.setBackgroundResource(
            if (savedStates[position]) R.drawable.ic_bookmark_saved else R.drawable.ic_bookmark
        )
        holder.saveBtn.setOnClickListener {
            savedStates[position] = !savedStates[position]
            holder.saveBtn.setBackgroundResource(
                if (savedStates[position]) R.drawable.ic_bookmark_saved else R.drawable.ic_bookmark
            )
            if (savedStates[position]) {
                Toast.makeText(holder.itemView.context, "Saved successfully", Toast.LENGTH_SHORT).show()
            }
        }

        holder.complimentBtn.setOnClickListener {
            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Choose a compliment")
                .setItems(compliments) { _, which ->
                    holder.complimentBtn.text = compliments[which]
                }
                .show()
        }

        CoroutineScope(Dispatchers.Main).launch {
            holder.excerptText.text = "Finding best excerpt…"
            val fullText = post.contentSlides.joinToString("\n\n")

            val excerpt = findBestExcerpt(
                context = holder.itemView.context,
                articleBody = fullText,
                userContext = userInterest,
                apiKey = BuildConfig.EXCERPT_API
            )

            holder.excerptText.text = excerpt
        }

        holder.readMoreBtn.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ArticleViewerActivity::class.java)
            intent.putExtra("title", post.title)
            intent.putExtra("author", post.author)
            intent.putExtra("body", post.contentSlides.joinToString("\n\n"))
            context.startActivity(intent)
        }
    }
}
