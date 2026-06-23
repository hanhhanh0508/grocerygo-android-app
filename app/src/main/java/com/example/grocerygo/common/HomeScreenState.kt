package com.example.grocerygo.common

import androidx.core.app.NotificationCompat.MessagingStyle.Message
import com.example.grocerygo.domain.models.BannerDataModels
import com.example.grocerygo.domain.models.CategoryDataModels
import com.example.grocerygo.domain.models.ProductDataModels
// Data class này dùng để lưu trữ trạng thái của màn hình chính

data class HomeScreenState(
    val isLoading:Boolean=true,
    val errorMessage: String? = null,
    val categories:List<CategoryDataModels>?=null,
    val products : List<ProductDataModels>? = null,
    val banners: List<BannerDataModels>?=null
)
