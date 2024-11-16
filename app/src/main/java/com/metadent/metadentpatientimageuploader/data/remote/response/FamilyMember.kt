package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class FamilyMember(
    @SerializedName("custodian")
    val custodian: Int,
    @SerializedName("existing_member_patient_id")
    val existingMemberPatientId: Int,
    @SerializedName("id")
    val id: Int,
    @SerializedName("member_citizen_service_number")
    val memberCitizenServiceNumber: String,
    @SerializedName("member_date_of_birth")
    val memberDateOfBirth: String,
    @SerializedName("member_first_name")
    val memberFirstName: String,
    @SerializedName("member_last_name")
    val memberLastName: String,
    @SerializedName("patient_id")
    val patientId: Int
)