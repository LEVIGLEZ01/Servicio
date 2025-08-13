package com.example.servicio9a

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id_usuario")
    val id: Int,

    @SerializedName("nombre")
    val name: String,

    @SerializedName("email")
    val email: String
)
