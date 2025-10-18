package com.tapp.mephifirstproject

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        var count = 0
        var index = 0
        val button = findViewById<Button>(R.id.button)
        val text = findViewById<TextView>(R.id.text)
        val texts = arrayOf("Текст 1", "Текст 2", "Текст 3")
        button.setOnClickListener {
            count +=1
            index +=1
            if (index >= texts.size){
                index = 0
            }
            text.text = texts[index]
            button.text = "Вы нажали $count раз"





        }

    }
}