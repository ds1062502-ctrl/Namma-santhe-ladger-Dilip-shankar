package com.nammasantheledger.utils

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SessionManager(context: Context) {
    private val preferences = context.getSharedPreferences("namma_session", Context.MODE_PRIVATE)
    private val _isLoggedIn = MutableStateFlow(preferences.getBoolean(KEY_LOGGED_IN, false))
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    fun createAccount(
        fullName: String,
        shopName: String,
        villageName: String,
        contact: String,
        password: String
    ): AuthResult {
        val normalizedContact = contact.trim()
        val users = getUsers().toMutableList()
        if (users.any { it.contact.equals(normalizedContact, ignoreCase = true) }) {
            return AuthResult.Error("Account already exists. Please sign in.")
        }

        val profile = StoredUser(
            fullName = fullName.trim(),
            shopName = shopName.trim(),
            villageName = villageName.trim(),
            contact = normalizedContact,
            password = password
        )
        users += profile
        saveUsers(users)
        persistSession(profile)
        return AuthResult.Success("Account created successfully.")
    }

    fun signIn(contact: String, password: String): AuthResult {
        val normalizedContact = contact.trim()
        val user = getUsers().firstOrNull {
            it.contact.equals(normalizedContact, ignoreCase = true)
        } ?: return AuthResult.Error("User not found. Please create an account.")

        if (user.password != password) {
            return AuthResult.Error("Incorrect password.")
        }

        persistSession(user)
        return AuthResult.Success("Welcome back, ${user.fullName}.")
    }

    private fun persistSession(user: StoredUser) {
        preferences.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_FULL_NAME, user.fullName)
            .putString(KEY_SHOP_NAME, user.shopName)
            .putString(KEY_VILLAGE_NAME, user.villageName)
            .putString(KEY_CONTACT, user.contact)
            .apply()
        _isLoggedIn.value = true
    }

    fun signOut() {
        preferences.edit()
            .remove(KEY_LOGGED_IN)
            .remove(KEY_FULL_NAME)
            .remove(KEY_SHOP_NAME)
            .remove(KEY_VILLAGE_NAME)
            .remove(KEY_CONTACT)
            .apply()
        _isLoggedIn.value = false
    }

    fun getProfile(): ShopProfile {
        return ShopProfile(
            fullName = preferences.getString(KEY_FULL_NAME, "Santhe Vendor") ?: "Santhe Vendor",
            shopName = preferences.getString(KEY_SHOP_NAME, "Namma Santhe Shop") ?: "Namma Santhe Shop",
            villageName = preferences.getString(KEY_VILLAGE_NAME, "Karnataka") ?: "Karnataka",
            contact = preferences.getString(KEY_CONTACT, "9876543210") ?: "9876543210"
        )
    }

    private fun getUsers(): List<StoredUser> {
        val raw = preferences.getString(KEY_USERS, "[]") ?: "[]"
        val json = JSONArray(raw)
        return buildList {
            for (index in 0 until json.length()) {
                val item = json.optJSONObject(index) ?: continue
                add(
                    StoredUser(
                        fullName = item.optString(KEY_FULL_NAME),
                        shopName = item.optString(KEY_SHOP_NAME),
                        villageName = item.optString(KEY_VILLAGE_NAME),
                        contact = item.optString(KEY_CONTACT),
                        password = item.optString(KEY_PASSWORD)
                    )
                )
            }
        }
    }

    private fun saveUsers(users: List<StoredUser>) {
        val json = JSONArray()
        users.forEach { user ->
            json.put(
                JSONObject()
                    .put(KEY_FULL_NAME, user.fullName)
                    .put(KEY_SHOP_NAME, user.shopName)
                    .put(KEY_VILLAGE_NAME, user.villageName)
                    .put(KEY_CONTACT, user.contact)
                    .put(KEY_PASSWORD, user.password)
            )
        }
        preferences.edit().putString(KEY_USERS, json.toString()).apply()
    }

    companion object {
        private const val KEY_LOGGED_IN = "logged_in"
        private const val KEY_FULL_NAME = "full_name"
        private const val KEY_SHOP_NAME = "shop_name"
        private const val KEY_VILLAGE_NAME = "village_name"
        private const val KEY_CONTACT = "contact"
        private const val KEY_PASSWORD = "password"
        private const val KEY_USERS = "users"
    }
}

data class ShopProfile(
    val fullName: String,
    val shopName: String,
    val villageName: String,
    val contact: String
)

data class StoredUser(
    val fullName: String,
    val shopName: String,
    val villageName: String,
    val contact: String,
    val password: String
)

sealed class AuthResult {
    data class Success(val message: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
}
