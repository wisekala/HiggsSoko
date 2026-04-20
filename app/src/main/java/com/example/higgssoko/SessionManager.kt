package com.example.higgssoko

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
 
class SessionManager(val context: Context) {
 
    private val prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
 
    fun isLoggedIn(): Boolean {
        return prefs.contains("username")
    }
 
    fun getUsername(): String {
        return prefs.getString("username", "User") ?: "User"
    }
 
    fun logout() {
        prefs.edit().clear().apply()
    }
 
    // âœ… Handles showing logged-in UI properly
    fun handleLoginUI(
        activity: AppCompatActivity,
        containerId: Int
    ) {
        if (isLoggedIn()) {
 
            // Hide Sign In & Sign Up buttons
            activity.findViewById<Button>(R.id.signin)?.visibility = View.GONE
            activity.findViewById<Button>(R.id.signup)?.visibility = View.GONE
 
            val parent = activity.findViewById<ViewGroup>(containerId)
            val inflater = LayoutInflater.from(activity)
 
            // âœ… Inflate WITHOUT attaching immediately
            val view = inflater.inflate(R.layout.layout_logged_in, parent, false)
 
            // âœ… Add it BELOW title (position 1)
            parent.addView(view, 1)
 
            val welcome = view.findViewById<TextView>(R.id.welcomeText)
            val logoutBtn = view.findViewById<Button>(R.id.logoutBtn)
 
            // Set welcome text
            welcome.text = "Welcome ${getUsername()}"
 
            // Logout logic
            logoutBtn.setOnClickListener {
                logout()
                activity.startActivity(Intent(activity, MainActivity::class.java))
                activity.finish()
            }
        }
    }
}
