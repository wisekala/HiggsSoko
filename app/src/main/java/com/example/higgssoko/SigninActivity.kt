package com.example.higgssoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the views by the use of their IDs
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signinButton =findViewById<Button>(R.id.signinBtn)

        signinButton.setOnClickListener {
//            specify the api endpoint
            val api= "https://wisemahnhiggs.alwaysdata.net/api/signin"
//            create a RequestParam Object that will enable to hold data as  package
            val data= RequestParams()
//            insert/add the two details i.e the email and password
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())
//            import helper class
            val helper = ApiHelper(applicationContext)
//            access the function post_login
            helper.post_login(api, data)
        }
    }
}