package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Patient(
    @SerializedName("BSN")
    val bSN: String,
    @SerializedName("birth_date")
    val birthDate: String,
    @SerializedName("citizen_service_number")
    val citizenServiceNumber: Any,
    @SerializedName("defaulter")
    val defaulter: Boolean,
    @SerializedName("family_members")
    val familyMembers: List<FamilyMember>,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("hasTreatmentPlan")
    val hasTreatmentPlan: Boolean,
    @SerializedName("house_number")
    val houseNumber: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("is_disabled")
    val isDisabled: Boolean,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("middle_name")
    val middleName: String,
    @SerializedName("no_appointment_creation")
    val noAppointmentCreation: Boolean,
    @SerializedName("patient_phone")
    val patientPhone: String,
    @SerializedName("postalCode")
    val postalCode: String
)