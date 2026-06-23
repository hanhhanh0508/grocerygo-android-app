package com.example.grocerygo.data.di

import com.example.grocerygo.data.repo.RepoImpl
import com.example.grocerygo.domain.repo.Repo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {   // <- Phải là abstract class

    @Binds
    @Singleton
    abstract fun bindRepo(
        repoImpl: RepoImpl
    ): Repo
}