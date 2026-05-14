package com.nammasantheledger.viewmodel

import androidx.lifecycle.ViewModel
import com.nammasantheledger.utils.SessionManager
import com.nammasantheledger.utils.ShopProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _profile = MutableStateFlow(sessionManager.getProfile())
    val profile: StateFlow<ShopProfile> = _profile.asStateFlow()

    fun logout() {
        sessionManager.signOut()
        _profile.value = sessionManager.getProfile()
    }
}
