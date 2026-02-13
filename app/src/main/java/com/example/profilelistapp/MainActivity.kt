/**
 * Course: MAD302 - Android Development
 * Lab: Lab 01
 * Name: Khushi Patel
 * Student ID: A00198843
 * Date: 2/13/2026

 */

package com.example.profilelistapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity



class MainActivity : AppCompatActivity() {

    // Mutable list to store Profile objects
    private val profiles = mutableListOf<Profile>()

    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var btnAdd: Button
    private lateinit var tvProfiles: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("Lifecycle", "onCreate called")

        // Initialize views
        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        btnAdd = findViewById(R.id.btnAdd)
        tvProfiles = findViewById(R.id.tvProfiles)

        // Button click logic
        btnAdd.setOnClickListener {

            // Read name from EditText
            val name = etName.text.toString()

            // Read age and convert to Int
            val age = etAge.text.toString().toInt()

            // Create Profile object
            val profile = Profile(name, age)

            // Add profile to list
            profiles.add(profile)

            // Update displayed profiles
            displayProfiles()
        }
    }

    /**
     * Displays all profiles using a for loop.
     */
    private fun displayProfiles() {
        var result = ""

        // Loop through profile list
        for (profile in profiles) {
            result += "${profile.name} – ${profile.age}\n"
        }

        tvProfiles.text = result
    }

    override fun onStart() {
        super.onStart()
        Log.d("Lifecycle", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Lifecycle", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Lifecycle", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Lifecycle", "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lifecycle", "onDestroy called")
    }
}
