package com.metadent.metadentpatientimageuploader.common

sealed class UiEvents {
    data class SnackBarEvents(val message:String): UiEvents()
    data class NavigationEvent(val route:String): UiEvents()
}