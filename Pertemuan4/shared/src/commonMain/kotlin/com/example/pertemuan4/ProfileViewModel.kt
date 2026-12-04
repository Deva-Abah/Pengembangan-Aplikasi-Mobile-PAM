package com.example.pertemuan4

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel yang mengelola state [ProfileUiState] dengan pola Unidirectional Data Flow (UDF),
 * termasuk fitur edit profil (state hoisting) dan pengaturan dark mode.
 */
class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    fun setDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(isDarkMode = enabled) }
    }

    fun toggleFollow() {
        _uiState.update { it.copy(isFollowed = !it.isFollowed) }
    }

    fun toggleContactDetails() {
        _uiState.update { it.copy(showContactDetails = !it.showContactDetails) }
    }

    fun startEditing() {
        _uiState.update { current ->
            current.copy(
                isEditing = true,
                draftName = current.name,
                draftTitle = current.title,
                draftBio = current.bio,
                draftEmail = current.email,
                draftPhone = current.phone,
                draftLocation = current.location,
                nameError = null
            )
        }
    }

    fun cancelEditing() {
        _uiState.update { it.copy(isEditing = false, nameError = null) }
    }

    fun onDraftNameChange(value: String) {
        _uiState.update {
            it.copy(
                draftName = value,
                nameError = if (value.isBlank()) "Nama tidak boleh kosong" else null
            )
        }
    }

    fun onDraftTitleChange(value: String) {
        _uiState.update { it.copy(draftTitle = value) }
    }

    fun onDraftBioChange(value: String) {
        _uiState.update { it.copy(draftBio = value) }
    }

    fun onDraftEmailChange(value: String) {
        _uiState.update { it.copy(draftEmail = value) }
    }

    fun onDraftPhoneChange(value: String) {
        _uiState.update { it.copy(draftPhone = value) }
    }

    fun onDraftLocationChange(value: String) {
        _uiState.update { it.copy(draftLocation = value) }
    }

    fun saveProfile() {
        val current = _uiState.value
        val trimmedName = current.draftName.trim()
        if (trimmedName.isEmpty()) {
            _uiState.update { it.copy(nameError = "Nama tidak boleh kosong") }
            return
        }

        _uiState.update { state ->
            state.copy(
                name = trimmedName,
                title = state.draftTitle.trim().ifEmpty { state.title },
                bio = state.draftBio.trim(),
                email = state.draftEmail.trim().ifEmpty { state.email },
                phone = state.draftPhone.trim().ifEmpty { state.phone },
                location = state.draftLocation.trim().ifEmpty { state.location },
                isEditing = false,
                nameError = null
            )
        }
    }
}
