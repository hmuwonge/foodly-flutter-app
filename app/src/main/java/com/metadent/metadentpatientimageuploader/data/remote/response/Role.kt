package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Role(
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("description")
    val description: Any,
    @SerializedName("guard_name")
    val guardName: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("isDefault")
    val isDefault: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("permissions")
    val permissions: List<Permission>,
    @SerializedName("pivot")
    val pivot: PivotX,
    @SerializedName("updated_at")
    val updatedAt: String
)