package com.example.dis.activity


import LibraryFragment
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dis.R
import com.example.dis.fragment.HomeFragment
import com.example.dis.fragment.MessagesFragment
import com.example.dis.fragment.PlaceholderFragment
import com.example.dis.fragment.ProfileFragment
import com.example.dis.fragment.SearchFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton


class MainActivity : AppCompatActivity() {
    private val homeFragment = HomeFragment()
    private val libraryFragment = LibraryFragment()
    private val searchFragment = SearchFragment()
    private val messagesFragment = MessagesFragment()
    private val profileFragment = ProfileFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction().replace(R.id.fragment_container, homeFragment).commit()

        findViewById<BottomNavigationView>(R.id.bottom_navigation).setOnNavigationItemSelectedListener {
            val fragment = when(it.itemId) {
                R.id.nav_home -> homeFragment
                R.id.nav_library -> libraryFragment
                R.id.nav_search -> searchFragment
                R.id.nav_messages -> messagesFragment
                R.id.nav_profile -> profileFragment
                else -> homeFragment
            }
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).commit()
            true
        }


    }
}
