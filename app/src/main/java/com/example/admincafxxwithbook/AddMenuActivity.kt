package com.example.admincafxxwithbook

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.admincafxxwithbook.databinding.ActivityAddMenuBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddMenuActivity : AppCompatActivity() {
    private lateinit var FoodName: String
    private lateinit var FoodPrice: String
    private lateinit var FoodDescription: String
    private var FoodImageUri: Uri? = null
    private lateinit var FoodIngredients: String


    // firebase
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase
    private val binding: ActivityAddMenuBinding by lazy {
        ActivityAddMenuBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        //initialize firebase
        auth = FirebaseAuth.getInstance()

        database = FirebaseDatabase.getInstance()
        binding.AddMenuBackButton.setOnClickListener {
            finish()
        }


        binding.AddItemButtonAdd.setOnClickListener {
            FoodName = binding.FoodNameAdd.text.toString().trim()
            FoodPrice = binding.FoodPriceAdd.text.toString().trim()
            FoodDescription = binding.FoodDescriInDetailAdd.text.toString().trim()
            FoodIngredients = binding.FoodIngredientsName.text.toString().trim()


        }

         val pickImage =
            registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
                if (uri != null) {
                    binding.AddFoodImage.setImageURI(uri)
                }
                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.PhoneNoProfile)) { v, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                    )
                    insets
                }
            }
    }
}