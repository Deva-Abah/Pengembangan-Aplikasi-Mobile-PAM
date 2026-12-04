package com.example.pertemuan4

/**
 * Representasi state UI untuk halaman profil, mencakup data profil,
 * preferensi tampilan (termasuk dark mode), dan state form edit profil.
 */
data class ProfileUiState(
    val name: String = "Deva Hafid Chairul Fani",
    val title: String = "Mobile Application Developer",
    val bio: String = "Mahasiswa Teknik Informatika yang antusias terhadap pengembangan aplikasi Android dan Multiplatform menggunakan Kotlin & Jetpack Compose. Gemar mempelajari arsitektur aplikasi modern dan UI/UX interaktif.",
    val email: String = "deva.123140026@student.itera.ac.id",
    val phone: String = "089515568660",
    val location: String = "Bandar Lampung, Indonesia",
    val isFollowed: Boolean = false,
    val showContactDetails: Boolean = true,
    val isDarkMode: Boolean = false,
    val isEditing: Boolean = false,
    val draftName: String = "",
    val draftTitle: String = "",
    val draftBio: String = "",
    val draftEmail: String = "",
    val draftPhone: String = "",
    val draftLocation: String = "",
    val nameError: String? = null
)
