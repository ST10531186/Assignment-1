package com.example.assignment1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.assignment1.ui.theme.Assignment1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.editTime)
        val resultText = findViewById<TextView>(R.id.textResult)
        val checkButton = findViewById<Button>(R.id.btnCheck)
        val resetButton = findViewById<Button>(R.id.btnReset)

        checkButton.setOnClickListener {
            val time = timeInput.text.toString().lowercase()

            if (time == "morning") {
                resultText.text = "Send a warm 'Good morning' text to a family member😁"

            } else if (time == "mid-morning") {
                resultText.text = "Reach out to a colleague with a quick 'Thank you'😊"

            } else if (time == "afternoon") {
                resultText.text = "Share a funny  meme or interesting link with a friend😂"

            } else if (time == "afternoon snack time") {
                resultText.text = "Send a quick 'thinking of you' message to your friend to brighten up their day❤️"

            } else if (time == "dinner") {
                resultText.text = "Call a friend or relative for a 5-minute catch-up😜"

            } else if (time == "after dinner/ night") {
                resultText.text = "Leave a thoughtful comment on a friend's post🤗"

            } else {
                resultText.text = "Please enter valid time of the day🙃"
            }

        }
        resetButton.setOnClickListener {
            timeInput.text.clear()
            resultText.text= "Result will appear here"
        }
    }
}