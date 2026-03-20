package com.example.loginroomdemo.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.loginroomdemo.data.AppDatabase
import com.example.loginroomdemo.databinding.ActivityLoginBinding
import com.example.loginroomdemo.repository.UserRepository
import com.example.loginroomdemo.utils.SessionManager
import com.example.loginroomdemo.viewmodel.UserViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var userViewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize DB
        val dao = AppDatabase.getDatabase(this).userDao()
        val repository = UserRepository(dao)
        userViewModel = UserViewModel(repository)

        // Login Button
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val user = withContext(Dispatchers.IO) {
                    userViewModel.login(email, password)
                }

                if (user != null) {
                    Toast.makeText(this@LoginActivity, "Login Successful", Toast.LENGTH_SHORT).show()

                    //  SAVE SESSION (FIX)
                    val session = SessionManager(this@LoginActivity)
                    session.saveUserId(user.id)

                    // Navigate to Dashboard
                    startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                    finish()

                } else {
                    Toast.makeText(this@LoginActivity, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 📝 Go to Register
        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}


//package com.example.loginroomdemo.ui
//
//import android.content.Intent
//import android.os.Bundle
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import com.example.loginroomdemo.data.AppDatabase
//import com.example.loginroomdemo.databinding.ActivityLoginBinding
//import com.example.loginroomdemo.repository.UserRepository
//import com.example.loginroomdemo.viewmodel.UserViewModel
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//
//class LoginActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityLoginBinding
//    private lateinit var userViewModel: UserViewModel
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityLoginBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        // Initialize Database & Repository & ViewModel
//        val dao = AppDatabase.getDatabase(this).userDao()
//        val repository = UserRepository(dao)
//        userViewModel = UserViewModel(repository)
//
//        // Login Button Click
//        binding.btnLogin.setOnClickListener {
//            val email = binding.etEmail.text.toString()
//            val password = binding.etPassword.text.toString()
//
//            if (email.isEmpty() || password.isEmpty()) {
//                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }
//
//            // Check credentials in background
//            CoroutineScope(Dispatchers.IO).launch {
//                val user = userViewModel.login(email, password)
//                runOnUiThread {
//                    if (user != null) {
//                        Toast.makeText(this@LoginActivity, "Login Successful", Toast.LENGTH_SHORT).show()
//                        // You can navigate to MainActivity or Dashboard here
//                        startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
//                        //finish()
//                    } else {
//                        Toast.makeText(this@LoginActivity, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
//                    }
//                }
//            }
//        }
//        // Navigate to Register Screen
//        binding.btnRegister.setOnClickListener {
//            val intent = Intent(this@LoginActivity, RegisterActivity::class.java)
//            startActivity(intent)
//        }
//    }
//}
