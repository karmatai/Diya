package com.example.dis.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.lifecycleScope
import android.widget.ProgressBar
import com.example.dis.R
import com.example.dis.model.FeedPost
import com.example.dis.adapter.FeedAdapter
import com.example.dis.repository.EssayRepository
import com.example.dis.utils.rankEssays
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private val apiKey = BuildConfig.EXCERPT_API

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.feed_recycler)
        val loadingSpinner = view.findViewById<ProgressBar>(R.id.loading_spinner)
        recyclerView.layoutManager = LinearLayoutManager(context)

        loadingSpinner.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE

        val userContext = "music, neon, courage"

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val allPosts = EssayRepository.getCombinedEssays(apiKey)
                val essays = allPosts.filterIsInstance<FeedPost.Essay>()

                val sortedEssays = try {
                    rankEssays(requireContext(), essays, userContext, apiKey)
                } catch (e: Exception) {
                    android.util.Log.e("HomeFragment", "Ranking failed: ${e.message}. Showing unsorted list.")
                    essays
                }

                recyclerView.adapter = FeedAdapter(sortedEssays, userInterest = userContext)

                loadingSpinner.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
            } catch (e: Exception) {
                loadingSpinner.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                e.printStackTrace()
                android.util.Log.e("HomeFragment", "Error loading articles: ${e.message}")

                recyclerView.adapter = FeedAdapter(emptyList(), userInterest = userContext)
            }
        }
    }
}
