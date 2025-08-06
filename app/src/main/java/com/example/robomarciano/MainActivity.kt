package com.example.robomarciano

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var inputEditText: EditText
    private lateinit var sendButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputEditText = findViewById(R.id.editTextInput)
        sendButton = findViewById(R.id.buttonSend)

        sendButton.setOnClickListener {
            val message = inputEditText.text.toString()
            val intent = Intent(this, ResponseActivity::class.java)
            intent.putExtra("mensagem", message)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        inputEditText.text.clear()
    }
}