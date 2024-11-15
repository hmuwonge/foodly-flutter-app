package com.metadent.metadentpatientimageuploader.domain.useCase

import com.metadent.metadentpatientimageuploader.domain.manager.LocalUserManager

class SaveAppEntryUseCase(private val localUserManager: LocalUserManager) {
    suspend operator fun invoke() {
        localUserManager.saveAppEntry()
    }
}