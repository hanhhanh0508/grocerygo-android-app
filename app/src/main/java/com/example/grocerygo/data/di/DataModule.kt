package com.example.grocerygo.data.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    // Cung cấp đối tượng FirebaseAuth duy nhất trong ứng dụng (Singleton)

    @Singleton
   @Provides
   fun provideFirebaseAuth():FirebaseAuth{

       return FirebaseAuth.getInstance()
   }
    // Cung cấp đối tượng FirebaseFirestore duy nhất trong ứng dụng (Singleton)

    @Singleton
    @Provides
    fun provideFirbaseFirestore():FirebaseFirestore{
        return FirebaseFirestore.getInstance()

    }


}