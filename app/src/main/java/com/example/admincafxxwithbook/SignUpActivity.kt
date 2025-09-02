package com.example.admincafxxwithbook

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.admincafxxwithbook.databinding.ActivitySignUpBinding
import com.example.admincafxxwithbook.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database

class SignUpActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var email: String
    private lateinit var password: String
    private lateinit var username: String
    private lateinit var nameOfRestaurant: String
    private lateinit var database: DatabaseReference
    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        //initalization firebase auth
        auth = Firebase.auth
        //initialize firebase database
        database = Firebase.database.reference


        val locationList = arrayOf("Jaipur", "Jammu", "Delhi", "Mumbai", "Kolkata")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, locationList)
        val autoCompleteList = binding.listOfLocation
        autoCompleteList.setAdapter(adapter)
        binding.CreateButtonAdmin.setOnClickListener {
            //get text from edittext
            email = binding.EmailOrPhoneAdmin.text.toString().trim()
            password = binding.PasswordOfSignUpAdmin.text.toString().trim()
            username = binding.nameOfOwnerAdmin.text.toString().trim()
            nameOfRestaurant = binding.NameOFRestaurantAdmin.text.toString().trim()
            if (email.isBlank() || password.isBlank() || username.isBlank() || nameOfRestaurant.isBlank()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                createAccount(email, password)
            }

        }
        binding.AlreadyAccountAdmin.setOnClickListener {
            val intent3 = Intent(this, LoginActivity::class.java)
            startActivity(intent3)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


private fun SignUpActivity.createAccount(email: String, password: String) {
    auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
        if (task.isSuccessful) {
            Toast.makeText(this, "Account Created Successfully", Toast.LENGTH_SHORT).show()
            saveUserData()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Account Creation Failed", Toast.LENGTH_SHORT).show()
            Log.d("TAG", "createAccount: Failure", task.exception)
        }
    }
}
    //save data into database
private fun saveUserData() {
    email = binding.EmailOrPhoneAdmin.text.toString().trim()
    password = binding.PasswordOfSignUpAdmin.text.toString().trim()
    username = binding.nameOfOwnerAdmin.text.toString().trim()
    nameOfRestaurant = binding.NameOFRestaurantAdmin.text.toString().trim()
    val user = UserModel(email, password, username, nameOfRestaurant)
    val userId = FirebaseAuth.getInstance().currentUser!!.uid
        //save userdata firebase database
    database.child("users").child(userId).setValue(user)

}
}

