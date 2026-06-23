package com.example.grocerygo.domain.useCase

import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.models.ProductDataModels
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllSuggestedProductsUseCase @Inject constructor(private val repo: Repo) {
    fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>> {
        return repo.getAllSuggestedProducts()
    }
}