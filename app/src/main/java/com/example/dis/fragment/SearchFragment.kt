package com.example.dis.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import com.example.dis.adapter.FeedAdapter
import com.example.dis.model.FeedPost
import com.example.dis.repository.EssayRepository
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import java.util.*

class SearchFragment : Fragment(R.layout.fragment_search) {
    private val recentSearches = arrayListOf("Chhatisgarh", "Bihar Election", "Pk", "India", "Lake Huron")
    private lateinit var recentList: LinearLayout
    private lateinit var searchEditText: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var feedAdapter: FeedAdapter
    private var allEssayPosts: List<FeedPost.Essay> = listOf()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find views
        recentList = view.findViewById(R.id.recent_searches_list)
        searchEditText = view.findViewById(R.id.search_bar)
        recyclerView = view.findViewById(R.id.search_results_recycler)

        recyclerView.layoutManager = LinearLayoutManager(context)

        // Call suspend function inside coroutine
        val apiKey = "d4189741bfaf48b09657171bceb7530d"
        lifecycleScope.launch {
            allEssayPosts = EssayRepository.getCombinedEssays(apiKey)
            // Initialize adapter with all posts
            feedAdapter = FeedAdapter(allEssayPosts, "")
            recyclerView.adapter = feedAdapter
        }

        // Do NOT display recent searches initially
        // displayRecentSearches()  // Remove or keep this commented

        // Filter as user types or presses search
        searchEditText.setOnEditorActionListener { _, _, _ ->
            val query = searchEditText.text.toString()
            filterEssays(query)
            addRecentSearch(query)
            displayRecentSearches() // Show recent searches after searching
            true
        }

        // Optional: instant filtering as text changes
        searchEditText.addTextChangedListener { editable ->
            val query = editable.toString()
            filterEssays(query)
            if (query.isNotBlank()) {
                addRecentSearch(query)
            } else {
                // Show all posts if query is empty
                // Update adapter immediately
                lifecycleScope.launch {
                    // No need to reload from repo, just reset adapter
                    feedAdapter = FeedAdapter(allEssayPosts, "")
                    recyclerView.adapter = feedAdapter
                }
            }
        }
    }

    private fun displayRecentSearches() {
        recentList.removeAllViews()
        if (recentSearches.isEmpty()) {
            recentList.visibility = View.GONE
            return
        } else {
            recentList.visibility = View.VISIBLE
        }
        for (search in recentSearches) {
            val row = LayoutInflater.from(context).inflate(R.layout.item_recent_search, recentList, false)
            row.findViewById<TextView>(R.id.recent_search_text).text = search
            row.findViewById<ImageView>(R.id.recent_search_clear).setOnClickListener {
                recentList.removeView(row)
                recentSearches.remove(search)
            }
            row.setOnClickListener {
                searchEditText.setText(search)
                filterEssays(search)
                displayRecentSearches() // Show recent searches on click
            }
            recentList.addView(row)
        }
    }

    private fun filterEssays(query: String) {
        val filtered = if (query.isBlank()) {
            allEssayPosts
        } else {
            allEssayPosts.filter { post ->
                post.title.contains(query, ignoreCase = true) ||
                        post.flair.contains(query, ignoreCase = true) ||
                        post.author.contains(query, ignoreCase = true) ||
                        post.contentSlides.any { it.contains(query, ignoreCase = true) }
            }
        }
        feedAdapter = FeedAdapter(filtered, query)
        recyclerView.adapter = feedAdapter
    }

    private fun addRecentSearch(query: String) {
        if (query.isNotBlank() && !recentSearches.contains(query)) {
            recentSearches.add(0, query)       // Add new query at the top
            if (recentSearches.size > 6)       // Keep recent searches limited to 6
                recentSearches.removeAt(recentSearches.size - 1)
            displayRecentSearches()             // Refresh the recent search UI
        }
    }
}
