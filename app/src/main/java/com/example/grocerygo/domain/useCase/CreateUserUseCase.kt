package com.example.grocerygo.domain.useCase

import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.models.UserData
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(private val repo: Repo) {
    fun createUser(userData: UserData): Flow<ResultState<String>> {
        return repo.registerUserWithEmailAndPassword(userData)

    }
}