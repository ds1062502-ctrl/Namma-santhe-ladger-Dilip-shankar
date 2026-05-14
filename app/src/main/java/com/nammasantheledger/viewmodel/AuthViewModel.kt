package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasantheledger.utils.AuthResult
import com.nammasantheledger.utils.SessionManager
import com.nammasantheledger.utils.ShopProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AuthFormState(
    val fullName: String = "",
    val shopName: String = "",
    val villageName: String = "",
    val contact: String = "",
    val password: String = ""
)

data class AuthUiState(
    val message: String? = null,
    val isError: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {
    val isLoggedIn = sessionManager.isLoggedIn.stateIn(
        scope = viewModelScope,
        started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5_000),
        initialValue = false
    )

    private val _form = MutableStateFlow(AuthFormState())
    val form: StateFlow<AuthFormState> = _form.asStateFlow()

    private val _profile = MutableStateFlow(sessionManager.getProfile())
    val profile: StateFlow<ShopProfile> = _profile.asStateFlow()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun updateForm(transform: (AuthFormState) -> AuthFormState) {
        _form.value = transform(_form.value)
    }

    fun signIn(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val data = _form.value
            if (data.contact.isBlank() || data.password.isBlank()) {
                _uiState.value = AuthUiState("Please enter contact and password.", true)
                return@launch
            }
            when (val result = sessionManager.signIn(data.contact, data.password)) {
                is AuthResult.Success -> {
                    _profile.value = sessionManager.getProfile()
                    _uiState.value = AuthUiState(result.message, false)
                    onSuccess()
                }
                is AuthResult.Error -> {
                    _uiState.value = AuthUiState(result.message, true)
                }
            }
        }
    }

    fun createAccount(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val data = _form.value
            if (
                data.fullName.isBlank() ||
                data.shopName.isBlank() ||
                data.villageName.isBlank() ||
                data.contact.isBlank() ||
                data.password.isBlank()
            ) {
                _uiState.value = AuthUiState("Please fill all account details.", true)
                return@launch
            }
            when (
                val result = sessionManager.createAccount(
                    fullName = data.fullName,
                    shopName = data.shopName,
                    villageName = data.villageName,
                    contact = data.contact,
                    password = data.password
                )
            ) {
                is AuthResult.Success -> {
                    _profile.value = sessionManager.getProfile()
                    _uiState.value = AuthUiState(result.message, false)
                    onSuccess()
                }
                is AuthResult.Error -> {
                    _uiState.value = AuthUiState(result.message, true)
                }
            }
        }
    }

    fun signOut() {
        sessionManager.signOut()
    }

    fun clearMessage() {
        _uiState.value = AuthUiState()
    }
}
