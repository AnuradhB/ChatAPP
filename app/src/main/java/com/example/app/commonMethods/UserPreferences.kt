package com.example.app.commonMethods


import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.app.presentation.DataReg
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(
    name = "user_pref"
)

class UserPreferences(
    private val context: Context
) {

    companion object {

        val NAME =
            stringPreferencesKey("name")

        val EMAIL =
            stringPreferencesKey("email")

        val PHONE =
            stringPreferencesKey("phone")

        val PASSWORD =
            stringPreferencesKey("password")

        val IS_LOGIN =
            booleanPreferencesKey("is_login")
    }

    suspend fun saveUser(
        user: DataReg
    ) {

        context.dataStore.edit { pref ->

            pref[NAME] = user.name

            pref[EMAIL] = user.email

            pref[PHONE] = user.phone

            pref[PASSWORD] = user.password

            pref[IS_LOGIN] = true
        }
    }

    val getUser: Flow<DataReg> =
        context.dataStore.data.map { pref ->

            DataReg(

                name =
                    pref[NAME] ?: "",

                email =
                    pref[EMAIL] ?: "",

                phone =
                    pref[PHONE] ?: "",

                password =
                    pref[PASSWORD] ?: ""
            )
        }

    val isLogin: Flow<Boolean> =
        context.dataStore.data.map { pref ->

            pref[IS_LOGIN] ?: false
        }

    suspend fun logout() {

        context.dataStore.edit {

            it.clear()
        }
    }
}