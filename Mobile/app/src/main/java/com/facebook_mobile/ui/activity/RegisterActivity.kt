package com.facebook_mobile.ui.activity

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.facebook_mobile.R
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.model.User
import java.util.Calendar

class RegisterActivity : AppCompatActivity() {

    lateinit var editTextFullName: EditText
    lateinit var editTextEmail: EditText
    lateinit var editTextPhoneNumber: EditText
    lateinit var editTextUserName: EditText
    lateinit var editTextPassword: EditText
    lateinit var editTextBirthday: EditText
    lateinit var btnPickDate: Button
    lateinit var btnRegister: Button
    lateinit var textviewLogin: TextView
    lateinit var radioGroupGender: RadioGroup
    fun init() {
        editTextFullName = findViewById<EditText>(R.id.edittext_fullname)
        editTextEmail = findViewById<EditText>(R.id.edittext_email)
        editTextPhoneNumber = findViewById<EditText>(R.id.edittext_phonenumber)
        editTextUserName = findViewById<EditText>(R.id.edittext_username)
        editTextPassword = findViewById<EditText>(R.id.edittext_password)
        editTextBirthday = findViewById<EditText>(R.id.edittext_birthday)
        btnPickDate = findViewById<Button>(R.id.btn_pick_date)
        btnRegister = findViewById<Button>(R.id.btn_register)
        radioGroupGender = findViewById<RadioGroup>(R.id.radiogroup_gender)
        textviewLogin = findViewById<TextView>(R.id.textview_login)
        textviewLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        btnRegister.setOnClickListener {
            registerNewUser();
        }
        btnPickDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val selectedDate = "$dayOfMonth/${month + 1}/$year"
                    val formattedDate = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth)
                    editTextBirthday.setText(formattedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            datePicker.show()
        }
    }

    fun registerNewUser() {
        val selectedId = radioGroupGender.checkedRadioButtonId
        val valueRadioGroup = radioGroupGender.indexOfChild(findViewById(selectedId))
        val gender = when (valueRadioGroup) {
            0 -> "Male"
            1 -> "Female"
            2 -> "Other"
            else -> "Other"
        }
        val user = User(fullName = editTextFullName.text.toString(), email = editTextEmail.text.toString(), phoneNumber = editTextPhoneNumber.text.toString(), username = editTextUserName.text.toString(), password = editTextPassword.text.toString(), dateOfBirth = editTextBirthday.text.toString(), gender = gender, profilePictureUrl = "" )
        val auth = Auth(this)
        auth.registerNewUser(user, onResult = {
            if (it) {
                startActivity(Intent(this, LoginActivity::class.java))
                Toast.makeText(this, "Register success", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Register failed", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        init()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}