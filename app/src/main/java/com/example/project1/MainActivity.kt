package com.example.project1

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Button


class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var textView3: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textView = findViewById(R.id.textView)
        var imageButton: ImageButton = findViewById(R.id.imageButton8)
        var editText: EditText  = findViewById(R.id.editTextText)
        var editText2: EditText = findViewById(R.id.editTextText2)
        textView3 = findViewById(R.id.textView3)
        var button2: Button = findViewById(R.id.button2)
        textView.text = "Hello, Friend! What's your name?"
        imageButton.setOnClickListener {
            textView3.visibility = View.VISIBLE
            editText2.visibility = View.VISIBLE

            if (editText.text.isEmpty())
                textView3.text = "How are you?"
            else {
                textView3.text = "How are you, " + editText.text + "?"
            }
        }
        button2.visibility = View.VISIBLE
        button2.setOnClickListener{
            val mood = editText2.text.toString()
            when(mood) {
                "good" -> {
                    imageButton.setImageResource(R.drawable.happycat)
                }

                "bad" -> {
                    imageButton.setImageResource(R.drawable.sadcat)
                }

                else -> {
                    textView3.text = "I don't understand"
                }
            }

        }
    }
}

