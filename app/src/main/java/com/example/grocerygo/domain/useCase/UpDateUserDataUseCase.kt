package com.example.grocerygo.domain.useCase

import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.models.UserDataParent
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class upDateUserDataUseCase @Inject constructor(private val repo: Repo) {
    fun upDateUserData(userDataParent:UserDataParent): Flow<ResultState<String>> {
        return repo.upDateUserData(userDataParent)
    }
}