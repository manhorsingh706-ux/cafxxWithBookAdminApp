package com.example.admincafxxwithbook

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.admincafxxwithbook.databinding.ActivityLoginBinding
import com.example.admincafxxwithbook.model.UserModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database

@Suppress("DEPRECATION")
class LoginActivity : AppCompatActivity() {
    private lateinit var email: String
    private lateinit var password: String
    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var googlesignInClient: GoogleSignInClient
    private val binding: ActivityLoginBinding by lazy { ActivityLoginBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        // below will help  to show the popup option of the google
        val googleSignInOptions = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id)).requestEmail().build()

        // initialize firebase auth
        auth = Firebase.auth

        //initialize firebase database
        database = Firebase.database.reference

        // initialize google  sign in
        googlesignInClient = GoogleSignIn.getClient(this, googleSignInOptions)

        binding.LoginButtonLogin.setOnClickListener {
            //get text from edittext
            email = binding.LoginEmail.text.toString().trim()
            password = binding.PasswordLogin.text.toString().trim()

            if (email.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                createUserAccount(email, password)
            }
        }

        binding.donthaveAccountAdmin.setOnClickListener {
            val intent2 = Intent(this, SignUpActivity::class.java)
            startActivity(intent2)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.GoogleButtonLogin.setOnClickListener {
            val signIntent = googlesignInClient.signInIntent
            Launcher.launch(signIntent)
        }
    }

    private fun createUserAccount(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val user = auth.currentUser
                Toast.makeText(this, "Login Successfully", Toast.LENGTH_SHORT).show()
                updateUi(user)
            } else {
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            val user = auth.currentUser
                            Toast.makeText(
                                this,
                                "Account not found so Account Created Successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                            saveUserData()
                            updateUi(user)
                        } else {
                            Toast.makeText(
                                this,
                                "Authentication Failed",
                                Toast.LENGTH_SHORT
                            ).show()
                            Log.d(
                                "Account",
                                "createUserAccount: Authentication Failed",
                                task.exception
                            )
                        }
                    }
            }
        }
    }

    private fun saveUserData() {
        email = binding.LoginEmail.text.toString().trim()
        password = binding.PasswordLogin.text.toString().trim()
        val user = UserModel(email, password)
        val userId = FirebaseAuth.getInstance().currentUser?.uid
        userId?.let {
            database.child("users").child(it).setValue(user)
        }
    }

    //launcher is used for google sign in
    private val Launcher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                if (task.isSuccessful) {
                    val account: GoogleSignInAccount = task.result
                    val credentials = GoogleAuthProvider.getCredential(account.idToken, null)
                    auth.signInWithCredential(credentials)
                        .addOnCompleteListener { authtask ->
                            if (authtask.isSuccessful) {
                                //successfully signed in with google
                                Toast.makeText(
                                    this,
                                    "Signed in with google successful!",
                                    Toast.LENGTH_SHORT
                                ).show()
                                val user = auth.currentUser
                                updateUi(user)
                            } else {
                                Toast.makeText(
                                    this,
                                    "Signed in with google failed!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                } else {
                    Toast.makeText(
                        this,
                        "Signed in with google failed!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
//check if user is already login
override fun  onStart(){
    super.onStart()
    val currentUser = auth.currentUser
    if(currentUser!=null){
        updateUi(currentUser)
    }
}
    private fun updateUi(user: FirebaseUser?) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}