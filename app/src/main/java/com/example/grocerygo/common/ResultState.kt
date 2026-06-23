package com.example.grocerygo.common
// Sealed class là lớp cha đại diện cho các trạng thái kết quả
sealed class ResultState<out T> {
    data class Success<T>(val data: T) : ResultState<T>()
    data class Error<T>(val message:String):ResultState<T>()
    data object Loading : ResultState<Nothing>()


}