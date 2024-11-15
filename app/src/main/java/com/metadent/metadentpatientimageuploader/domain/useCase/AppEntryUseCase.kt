package com.metadent.metadentpatientimageuploader.domain.useCase

data class AppEntryUseCase(
    val readAppEntryUseCase: ReadAppEntryUseCase,
    val saveAppEntryUseCase: SaveAppEntryUseCase,
)