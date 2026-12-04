package com.example.pertemuan4

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProfileViewModelTest {

    @Test
    fun initialStateHasExpectedDefaults() {
        val viewModel = ProfileViewModel()
        val state = viewModel.uiState.value

        assertEquals("Deva Hafid Chairul Fani", state.name)
        assertEquals("Mobile Application Developer", state.title)
        assertFalse(state.isDarkMode)
        assertFalse(state.isEditing)
        assertFalse(state.isFollowed)
        assertTrue(state.showContactDetails)
        assertNull(state.nameError)
    }

    @Test
    fun darkModeIsStoredAndToggledInViewModel() {
        val viewModel = ProfileViewModel()

        viewModel.toggleDarkMode()
        assertTrue(viewModel.uiState.value.isDarkMode)

        viewModel.toggleDarkMode()
        assertFalse(viewModel.uiState.value.isDarkMode)

        viewModel.setDarkMode(true)
        assertTrue(viewModel.uiState.value.isDarkMode)
    }

    @Test
    fun editProfileSavesUpdatedDataAndPreservesOriginalUntilSaved() {
        val viewModel = ProfileViewModel()
        val originalName = viewModel.uiState.value.name

        viewModel.startEditing()
        assertTrue(viewModel.uiState.value.isEditing)
        assertEquals(originalName, viewModel.uiState.value.draftName)

        viewModel.onDraftNameChange("  Deva Hafid  ")
        viewModel.onDraftTitleChange("Kotlin Multiplatform Engineer")
        viewModel.onDraftBioChange("Bio baru untuk profil.")
        viewModel.onDraftEmailChange("deva.baru@example.com")
        viewModel.onDraftPhoneChange("081234567890")
        viewModel.onDraftLocationChange("Jakarta, Indonesia")

        // Data profil tersimpan belum berubah sebelum saveProfile() dipanggil
        assertEquals(originalName, viewModel.uiState.value.name)

        viewModel.saveProfile()
        val updated = viewModel.uiState.value
        assertFalse(updated.isEditing)
        assertEquals("Deva Hafid", updated.name)
        assertEquals("Kotlin Multiplatform Engineer", updated.title)
        assertEquals("Bio baru untuk profil.", updated.bio)
        assertEquals("deva.baru@example.com", updated.email)
        assertEquals("081234567890", updated.phone)
        assertEquals("Jakarta, Indonesia", updated.location)
        assertNull(updated.nameError)
    }

    @Test
    fun saveProfileRejectsBlankName() {
        val viewModel = ProfileViewModel()
        val originalName = viewModel.uiState.value.name

        viewModel.startEditing()
        viewModel.onDraftNameChange("   ")
        viewModel.saveProfile()

        val state = viewModel.uiState.value
        assertTrue(state.isEditing)
        assertNotNull(state.nameError)
        assertEquals(originalName, state.name)
    }

    @Test
    fun cancelEditingDiscardsDraftChanges() {
        val viewModel = ProfileViewModel()
        val originalName = viewModel.uiState.value.name

        viewModel.startEditing()
        viewModel.onDraftNameChange("Nama Sementara")
        viewModel.cancelEditing()

        val state = viewModel.uiState.value
        assertFalse(state.isEditing)
        assertNull(state.nameError)
        assertEquals(originalName, state.name)
    }

    @Test
    fun toggleFollowAndContactDetailsUpdateState() {
        val viewModel = ProfileViewModel()

        viewModel.toggleFollow()
        assertTrue(viewModel.uiState.value.isFollowed)

        viewModel.toggleContactDetails()
        assertFalse(viewModel.uiState.value.showContactDetails)
    }
}
