package com.example.grocerygo.domain.useCase

import android.net.Uri


import com.example.grocerygo.common.ResultState
import com.example.grocerygo.domain.models.CartDataModels
import com.example.grocerygo.domain.models.UserDataParent
import com.example.grocerygo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class userProfileImageUseCase @Inject constructor(private val repo: Repo) {
    fun userProfileImage(uri:Uri): Flow<ResultState<String>> {
        return repo.userProfileImage(uri)
    }
}