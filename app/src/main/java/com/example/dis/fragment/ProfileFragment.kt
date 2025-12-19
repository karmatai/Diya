package com.example.dis.fragment

// com/example/dis/fragment/ProfileFragment.kt

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.example.dis.R
import com.example.dis.model.UserManager
import android.widget.EditText
import android.widget.Button

class ProfileFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val interestsEdit = view.findViewById<EditText>(R.id.edit_interests)
        val saveButton = view.findViewById<Button>(R.id.save_interests_btn)

        // Set current interests
        interestsEdit.setText(UserManager.currentUser.interests.joinToString(", "))

        saveButton.setOnClickListener {
            val newInterests = interestsEdit.text.toString()
                .split(",").map { it.trim() }.filter { it.isNotEmpty() }
            UserManager.currentUser = UserManager.currentUser.copy(interests = newInterests)

            // Optionally: notify HomeFragment to refresh its feed
        }
    }
}
