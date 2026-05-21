package com.example.helloworldwithjetpack.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.helloworldwithjetpack.model.UserData
import com.example.helloworldwithjetpack.model.UserRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    val userRepository: UserRepository = UserRepository()

    private val _userData = MutableLiveData<UserData>()
    val userData: LiveData<UserData> = _userData

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun getUserData() {
        // Fetch user data from the repository and update LiveData
        // This should ideally be done in a background thread (e.g., using Coroutines)
        // For simplicity, we will just call the repository method directly here
        // In a real application, you should handle this asynchronously
        _isLoading.postValue(true)
        viewModelScope.launch {
            val data = userRepository.fetchUserData()
            _userData.value = data
            _isLoading.postValue(false)
        }

    }
}