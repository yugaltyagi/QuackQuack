package com.example.quackquack

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    lateinit var quoteText: TextView
    lateinit var authorText: TextView
    lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        quoteText = findViewById(R.id.quotetext)
        authorText = findViewById(R.id.authorText)
        button = findViewById(R.id.newJokeButton)

        // Single click listener
        button.setOnClickListener {
            fetchDadQuote()
        }
    }

    private fun fetchDadQuote() {
        DadJokeClient.instance.getRandomQuote().enqueue(object : Callback<DadJoke> {

            override fun onResponse(call: Call<DadJoke>, response: Response<DadJoke>) {
                if (response.isSuccessful && response.body() != null) {
                    val quote = response.body()!!
                    quoteText.text = "\"${quote.joke}\""
                    authorText.text = "- Dad"
                } else {
                    quoteText.text = "Quack Quack is Silent"
                    authorText.text = "Quack Son"
                }
            }

            override fun onFailure(call: Call<DadJoke>, t: Throwable) {
                quoteText.text = "QuackQuack is Sleeping :("
                authorText.text = "Error: ${t.message}"
            }
        })
    }
}
