package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Permission(
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("group")
    val group: String,
    @SerializedName("guard_name")
    val guardName: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("modules")
    val modules: Any,
    @SerializedName("name")
    val name: String,
    @SerializedName("parent")
    val parent: String,
    @SerializedName("pivot")
    val pivot: Pivot,
    @SerializedName("updated_at")
    val updatedAt: String
)