package com.example.passwordmanager.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.passwordmanager.data.PasswordEntry
import com.example.passwordmanager.data.PasswordRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class PasswordViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = PasswordRepository(app.applicationContext)

    private val refreshTrigger = MutableStateFlow(0)

    val entries: StateFlow<List<PasswordEntry>> = refreshTrigger
        .flatMapLatest { repo.entries }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val darkTheme: StateFlow<Boolean> = repo.darkTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun refresh() {
        refreshTrigger.value = refreshTrigger.value + 1
    }

    fun add(site: String, login: String, password: String) = viewModelScope.launch {
        repo.add(PasswordEntry(site = site, login = login, password = password))
    }

    fun delete(id: String) = viewModelScope.launch {
        repo.delete(id)
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        repo.setDarkTheme(enabled)
    }
}