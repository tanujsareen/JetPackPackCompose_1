package com.example.helloworldwithjetpack.model

import kotlinx.coroutines.delay

class UserRepository {

   suspend fun fetchUserData(): UserData {
        // Simulate fetching user data from a data source
       delay(2000) // Simulating network delay
        val userData = UserData()
        userData.name = "Tanuj Sareen"
        userData.email = "tanujsareen06@gmail.com"
        userData.age = 36
        return userData
    }
}
