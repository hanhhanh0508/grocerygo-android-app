package com.example.grocerygo.domain.useCase

import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.BannerDataModels
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBannerUseCase @Inject constructor(private val repo: Repo) {
    fun getBannerUseCase(): Flow<ResultState<List<BannerDataModels>>> {
        return repo.getBanner()
    }
}