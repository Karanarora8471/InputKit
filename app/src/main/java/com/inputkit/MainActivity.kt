package com.inputkit

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.inputkitlibrary.enablePasswordValidation

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val etInput = findViewById<EditText>(R.id.etInput)
        etInput.enablePasswordValidation()

        //  Use your dependency

    }
}