package com.example.grocerygo.domain.models

import androidx.compose.runtime.mutableStateMapOf

data class UserData(
    val fastName:String = "",
    val lastName: String="",
    val email: String="",
    val password: String="",
    val phoneNumber: String="",
    val address: String="",
    val profileImage: String="",


    ){
    // Phương thức chuyển đổi dữ liệu UserData thành Map<String, Any> để dễ dàng lưu trữ vào Firestore

    fun toMap():Map<String,Any>{
        val map= mutableStateMapOf<String, Any>()
        map["fastName"]=fastName
        map["lastName"]=lastName
        map["email"]=email
        map["password"]=password
        map["phoneNumber"]=phoneNumber
        map["address"]=address
        map["profileImage"]=profileImage
        return map



    }
}

data class UserDataParent(
    val nodeId:String = "",
    val userData:UserData = UserData()
)
