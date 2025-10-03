package com.example.emailapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // define objects for edit text and button
    private lateinit var button: Button
    private lateinit var sendTo: EditText
    private lateinit var subject: EditText
    private lateinit var body: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Getting instance of edittext and button
        sendTo = findViewById(R.id.editText1)
        subject = findViewById(R.id.editText2)
        body = findViewById(R.id.editText3)
        button = findViewById(R.id.button)

        // attach setOnClickListener to button with Intent object define in it
        button.setOnClickListener {
            val emailSend = sendTo.text.toString()
            val emailSubject = subject.text.toString()
            val emailBody = body.text.toString()

            // define Intent object with action attribute as ACTION_SEND
            val intent = Intent(Intent.ACTION_SEND)

            // add three fields to intent using putExtra function
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf(emailSend))
            intent.putExtra(Intent.EXTRA_SUBJECT, emailSubject)
            intent.putExtra(Intent.EXTRA_TEXT, emailBody)

            // set type of intent
            intent.type = "message/rfc822"

            // startActivity with intent with chooser as Email client using createChooser function
            startActivity(Intent.createChooser(intent, "Choose an Email client :"))
        }
    }
}
