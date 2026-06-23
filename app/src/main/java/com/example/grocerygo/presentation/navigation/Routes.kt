package com.example.grocerygo.presentation.navigation

import kotlinx.serialization.Serializable

sealed class SubNavigation{
    // sealed class đảm bảo rằng chỉ có các lớp con có thể kế thừa.
    @Serializable
    object LoginSingUpScreen:SubNavigation()
    @Serializable
    object MainHomeScreen:SubNavigation()

}
// Lớp Routes định nghĩa các route khác nhau mà người dùng có thể di chuyển trong ứng dụng.

sealed class Routes{
    @Serializable
    object LoginScreen
    @Serializable
    object SingUpScreen
    @Serializable
    object HomeScreen
    @Serializable
    object ProfileScreen
    @Serializable
    object WishListScreen
    @Serializable
    object CartScreen
    @Serializable
    data class CheckoutScreen(val productID:String)
    @Serializable
    object PayScreen
    @Serializable
    object SeeAllProductScreen
    @Serializable
    data class EachProductDetailsScreen(val productID:String)
    @Serializable
    object AllCategoriesScreen
    @Serializable
    data class EachCategoryItemsScreens(val categoryName:String)


}