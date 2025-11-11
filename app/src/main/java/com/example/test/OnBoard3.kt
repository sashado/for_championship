package com.example.test

import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OnBoard3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_on_board3)

        val btnSignUp : Button = findViewById(R.id.btnOnBoard3SignUp)
        btnSignUp.setOnClickListener{
            startActivity(Intent(this, SignUp::class.java))
        }

        val alreadyHave : TextView = findViewById(R.id.textOnBoard3AlreadyHave)

        val span : SpannableString = SpannableString(Html.fromHtml("${alreadyHave.text} <font color=#0560FA>Sign Up</font>", 0))
        val clickSpan : ClickableSpan = object:ClickableSpan() {
            override fun onClick(p0: View) {
                startActivity(Intent(this@OnBoard3, SignUp::class.java))
            }
        }
        span.setSpan(clickSpan,span.length-7, span.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        alreadyHave.text = span
        alreadyHave.movementMethod = LinkMovementMethod.getInstance()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}