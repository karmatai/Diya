package com.example.dis.adapter
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import android.view.LayoutInflater

class EssaySlideAdapter(private val slides: List<String>) : RecyclerView.Adapter<EssaySlideAdapter.EssaySlideViewHolder>() {
    class EssaySlideViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val contentText: TextView = view.findViewById(R.id.slide_content)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EssaySlideViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_essay_slide, parent, false)
        return EssaySlideViewHolder(view)
    }

    override fun getItemCount() = slides.size

    override fun onBindViewHolder(holder: EssaySlideViewHolder, position: Int) {
        holder.contentText.text = slides[position]
    }
}
