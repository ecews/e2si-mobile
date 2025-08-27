package org.ecews.e2si.core.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import org.ecews.e2si.features.authentication.data.remote.dto.AuthenticationResponse
import javax.inject.Inject
import kotlin.apply
import kotlin.collections.remove

class SharedPrefHelper @Inject constructor(@ApplicationContext context: Context) {
    private val regularPrefs: SharedPreferences = context.getSharedPreferences(ApplicationConfigs.PREF_NAME, Context.MODE_PRIVATE)

    // Save access token, refresh token, roles, and other app data
    fun saveSessionData(auth: AuthenticationResponse) {
        regularPrefs.edit {
            putString(ApplicationConfigs.TOKEN_KEY, auth.accessToken)
            putString(ApplicationConfigs.REFRESH_KEY, auth.refreshToken)
            putStringSet(ApplicationConfigs.ROLES_KEY, auth.roles.toSet())
            putString(ApplicationConfigs.USER_NAMES, auth.username)
            putString(ApplicationConfigs.DATIM_CODE, auth.datimCode)
        }
    }

    fun removeSessionData(){
        regularPrefs.edit().apply {
            remove(ApplicationConfigs.TOKEN_KEY)
            remove(ApplicationConfigs.REFRESH_KEY)
            remove(ApplicationConfigs.ROLES_KEY)
            remove(ApplicationConfigs.USER_NAMES)
            remove(ApplicationConfigs.DATIM_CODE)
            apply()
        }
    }

    private val encryptedPrefs: SharedPreferences by lazy {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        EncryptedSharedPreferences.create(
            context,
            "secure_prefs",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    // --- Regular Preferences ---
    fun getToken(): String? = regularPrefs.getString(ApplicationConfigs.TOKEN_KEY, null)

    fun getRoles(): MutableSet<String>? = regularPrefs.getStringSet(ApplicationConfigs.ROLES_KEY, null)

    fun saveTokenAndRoles(token: String, roles: Set<String>) {
        regularPrefs.edit().apply {
            putString(ApplicationConfigs.TOKEN_KEY, token)
            putStringSet(ApplicationConfigs.ROLES_KEY, roles)
            apply()
        }
    }

    // --- Encrypted Preferences for credentials ---
    fun saveCredentials(username: String, password: String) {
        encryptedPrefs.edit().apply {
            putString(ApplicationConfigs.SAVED_USERNAME, username)
            putString(ApplicationConfigs.SAVED_PASSWORD, password)
            apply()
        }
    }

    fun saveIsSpecialist (value: Boolean){
        regularPrefs.edit().apply(){
            putBoolean("isSpecialist", value)
            apply()
        }
    }

    fun getSavedUsername(): String? = encryptedPrefs.getString(ApplicationConfigs.SAVED_USERNAME, null)

    fun getSavedPassword(): String? = encryptedPrefs.getString(ApplicationConfigs.SAVED_PASSWORD, null)

    fun getIsSpecialist(): Boolean? = regularPrefs.getBoolean("isSpecialist", false)

    fun getDatimCode(): String? = regularPrefs.getString(ApplicationConfigs.DATIM_CODE, null)

    fun getUsername(): String? = regularPrefs.getString(ApplicationConfigs.USER_NAMES, null)

    fun clearCredentials() {
        encryptedPrefs.edit { clear() }
    }
}