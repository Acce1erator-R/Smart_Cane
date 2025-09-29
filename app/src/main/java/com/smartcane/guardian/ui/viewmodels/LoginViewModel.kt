package com.smartcane.guardian.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    
    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState
    
    sealed class LoginState {
        object Loading : LoginState()
        object Success : LoginState()
        data class Error(val message: String) : LoginState()
        object VerificationSent : LoginState()
    }
    
    fun signInWithPassword(phone: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            
            // Simulate API call
            delay(1500)
            
            // Mock validation
            if (phone.isNotEmpty() && password.length >= 6) {
                _loginState.value = LoginState.Success
            } else {
                _loginState.value = LoginState.Error("Invalid credentials")
            }
        }
    }
    
    fun verifyCode(code: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            
            // Simulate API call
            delay(1000)
            
            // Mock validation
            if (code.length == 6) {
                _loginState.value = LoginState.Success
            } else {
                _loginState.value = LoginState.Error("Invalid verification code")
            }
        }
    }
    
    fun requestPasswordReset(phone: String) {
        viewModelScope.launch {
            // Simulate sending verification code
            delay(500)
            _loginState.value = LoginState.VerificationSent
        }
    }
    
    fun loginWithWeChat() {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            
            // Simulate WeChat login flow
            delay(2000)
            _loginState.value = LoginState.Success
        }
    }
    
    fun loginWithQQ() {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            
            // Simulate QQ login flow
            delay(2000)
            _loginState.value = LoginState.Success
        }
    }
}