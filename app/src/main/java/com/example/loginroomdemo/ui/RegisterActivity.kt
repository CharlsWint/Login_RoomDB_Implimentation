package com.example.loginroomdemo.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginroomdemo.data.AppDatabase
import com.example.loginroomdemo.data.User
import com.example.loginroomdemo.databinding.ActivityRegisterBinding
import com.example.loginroomdemo.repository.UserRepository
import com.example.loginroomdemo.viewmodel.UserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var userViewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Database & Repository & ViewModel
        val dao = AppDatabase.getDatabase(this).userDao()
        val repository = UserRepository(dao)
        userViewModel = UserViewModel(repository)

        // Register Button Click
        binding.btnRegister.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            // Basic validation
            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save user in background
            CoroutineScope(Dispatchers.IO).launch {
                val existingUser = repository.login(email, password)
                if (existingUser != null) {
                    runOnUiThread {
                        Toast.makeText(
                            this@RegisterActivity,
                            "User already exists",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    val user = User(username = username, email = email, password = password)
                    userViewModel.registerUser(user)
                    runOnUiThread {
                        Toast.makeText(this@RegisterActivity, "User Registered", Toast.LENGTH_SHORT).show()
                        // Go to Login screen
                        startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                        finish()
                    }
                }
            }
        }
    }
}