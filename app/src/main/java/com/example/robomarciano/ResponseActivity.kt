package com.example.robomarciano

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.robomarciano.`class`.RoboMarciano

class ResponseActivity : AppCompatActivity() {
    private val robo = RoboMarciano()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_response)

        val message = intent.getStringExtra("mensagem") ?: ""
        val response = robo.responda(message)

        val textViewResponse: TextView = findViewById(R.id.textViewResponse)
        textViewResponse.text = response

        val buttonBack: Button = findViewById(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish()
        }
    }
}