package com.example.admincafxxwithbook.model

import com.google.firebase.auth.ActionCodeEmailInfo

data class UserModel(
    val emailAdmin: String?,
    val passwordAdmin: String?,
    val usernameAdmin: String? = null,
    val nameOfRestaurantAdmin: String? = null
)
