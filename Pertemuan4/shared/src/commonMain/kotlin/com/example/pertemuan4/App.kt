package com.example.pertemuan4

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.resources.painterResource
import pertemuan3.shared.generated.resources.Res
import pertemuan3.shared.generated.resources.compose_multiplatform

/**
 * Entry point utama aplikasi Profile App yang menghubungkan [ProfileViewModel]
 * dengan tema [ProfileTheme] (termasuk Dark Mode) dan [ProfileScreen].
 */
@Composable
fun App(
    profileViewModel: ProfileViewModel = viewModel { ProfileViewModel() }
) {
    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()

    ProfileTheme(darkTheme = uiState.isDarkMode) {
        ProfileScreen(
            uiState = uiState,
            onToggleDarkMode = profileViewModel::setDarkMode,
            onToggleFollow = profileViewModel::toggleFollow,
            onToggleContactDetails = profileViewModel::toggleContactDetails,
            onStartEditing = profileViewModel::startEditing,
            onDraftNameChange = profileViewModel::onDraftNameChange,
            onDraftTitleChange = profileViewModel::onDraftTitleChange,
            onDraftBioChange = profileViewModel::onDraftBioChange,
            onDraftEmailChange = profileViewModel::onDraftEmailChange,
            onDraftPhoneChange = profileViewModel::onDraftPhoneChange,
            onDraftLocationChange = profileViewModel::onDraftLocationChange,
            onSaveProfile = profileViewModel::saveProfile,
            onCancelEditing = profileViewModel::cancelEditing
        )
    }
}

/**
 * Layar utama profil yang bersifat stateless (state hoisted dari [ProfileViewModel]).
 */
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onToggleDarkMode: (Boolean) -> Unit,
    onToggleFollow: () -> Unit,
    onToggleContactDetails: () -> Unit,
    onStartEditing: () -> Unit,
    onDraftNameChange: (String) -> Unit,
    onDraftTitleChange: (String) -> Unit,
    onDraftBioChange: (String) -> Unit,
    onDraftEmailChange: (String) -> Unit,
    onDraftPhoneChange: (String) -> Unit,
    onDraftLocationChange: (String) -> Unit,
    onSaveProfile: () -> Unit,
    onCancelEditing: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileTopBar(
                isDarkMode = uiState.isDarkMode,
                onToggleDarkMode = onToggleDarkMode
            )

            Spacer(modifier = Modifier.height(18.dp))

            ProfileHeader(
                avatarPainter = painterResource(Res.drawable.compose_multiplatform),
                name = uiState.name,
                title = uiState.title
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onToggleFollow,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (uiState.isFollowed) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.primary
                        }
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(text = if (uiState.isFollowed) "✓ Mengikuti" else "+ Ikuti Profil")
                }

                OutlinedButton(
                    onClick = onStartEditing,
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(text = "✏️ Edit Profil")
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            ProfileCard(title = "Tentang Saya") {
                Text(
                    text = uiState.bio,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Justify
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            ProfileCard(title = "Informasi Kontak") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onToggleContactDetails,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    ) {
                        Text(
                            text = if (uiState.showContactDetails) {
                                "Sembunyikan Kontak ▲"
                            } else {
                                "Tampilkan Kontak ▼"
                            },
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    AnimatedVisibility(
                        visible = uiState.showContactDetails,
                        enter = fadeIn() + slideInVertically(),
                        exit = fadeOut() + slideOutVertically()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                        ) {
                            InfoItem(
                                iconText = "✉️",
                                label = "Email",
                                value = uiState.email
                            )
                            InfoItem(
                                iconText = "📞",
                                label = "Phone",
                                value = uiState.phone
                            )
                            InfoItem(
                                iconText = "📍",
                                label = "Location",
                                value = uiState.location
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.isEditing) {
        EditProfileDialog(
            name = uiState.draftName,
            title = uiState.draftTitle,
            bio = uiState.draftBio,
            email = uiState.draftEmail,
            phone = uiState.draftPhone,
            location = uiState.draftLocation,
            nameError = uiState.nameError,
            onNameChange = onDraftNameChange,
            onTitleChange = onDraftTitleChange,
            onBioChange = onDraftBioChange,
            onEmailChange = onDraftEmailChange,
            onPhoneChange = onDraftPhoneChange,
            onLocationChange = onDraftLocationChange,
            onSave = onSaveProfile,
            onCancel = onCancelEditing
        )
    }
}

@Preview
@Composable
fun ProfileScreenLightPreview() {
    ProfileTheme(darkTheme = false) {
        ProfileScreen(
            uiState = ProfileUiState(),
            onToggleDarkMode = {},
            onToggleFollow = {},
            onToggleContactDetails = {},
            onStartEditing = {},
            onDraftNameChange = {},
            onDraftTitleChange = {},
            onDraftBioChange = {},
            onDraftEmailChange = {},
            onDraftPhoneChange = {},
            onDraftLocationChange = {},
            onSaveProfile = {},
            onCancelEditing = {}
        )
    }
}

@Preview
@Composable
fun ProfileScreenDarkPreview() {
    ProfileTheme(darkTheme = true) {
        ProfileScreen(
            uiState = ProfileUiState(isDarkMode = true),
            onToggleDarkMode = {},
            onToggleFollow = {},
            onToggleContactDetails = {},
            onStartEditing = {},
            onDraftNameChange = {},
            onDraftTitleChange = {},
            onDraftBioChange = {},
            onDraftEmailChange = {},
            onDraftPhoneChange = {},
            onDraftLocationChange = {},
            onSaveProfile = {},
            onCancelEditing = {}
        )
    }
}
