package com.example.grocerygo.domain.useCase

import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.models.ProductDataModels
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSpecificCategoryItems @Inject constructor(private val repo: Repo) {
    fun getSpecificCategoryItems(categoryName:String): Flow<ResultState<List<ProductDataModels>>> {
        return repo.getSpecificCategoryItems(categoryName)
    }
}