package com.example.higgssoko

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
//    declare global variables
    lateinit var tts : TextToSpeech
    var isPaused = false
    var textToSpeak = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch edittext and 2 buttons
        val editText = findViewById<EditText>(R.id.edittext)
        val speakButton = findViewById<Button>(R.id.speak)
        val stopButton = findViewById<Button>(R.id.stop)


// Initialize TTS
        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.JAPAN
            }
        }

        // Speak
        speakButton.setOnClickListener {
            textToSpeak = editText.text.toString()

            if (textToSpeak.isNotEmpty()) {
                tts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, null)
                isPaused = false
            }
        }


        // Stop
        stopButton.setOnClickListener {
            tts.stop()
            isPaused = false
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}

