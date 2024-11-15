package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("account_number")
    val accountNumber: Any,
    @SerializedName("agb_code")
    val agbCode: Any,
    @SerializedName("alt_phone")
    val altPhone: Any,
    @SerializedName("alternative_phone")
    val alternativePhone: Any,
    @SerializedName("attendance_time_id")
    val attendanceTimeId: Any,
    @SerializedName("availability")
    val availability: List<Availability>,
    @SerializedName("bank_ban_number")
    val bankBanNumber: Any,
    @SerializedName("bank_name")
    val bankName: Any,
    @SerializedName("basic_salary")
    val basicSalary: Any,
    @SerializedName("big_code")
    val bigCode: String,
    @SerializedName("big_expiry_date")
    val bigExpiryDate: String,
    @SerializedName("branch_address")
    val branchAddress: Any,
    @SerializedName("branch_id")
    val branchId: Int,
    @SerializedName("business_email")
    val businessEmail: Any,
    @SerializedName("business_phone")
    val businessPhone: Any,
    @SerializedName("cell_phone")
    val cellPhone: Any,
    @SerializedName("change_mfa")
    val changeMfa: Int,
    @SerializedName("city_id")
    val cityId: Any,
    @SerializedName("contract_end_date")
    val contractEndDate: String,
    @SerializedName("contract_start_date")
    val contractStartDate: String,
    @SerializedName("country_id")
    val countryId: Any,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("date_of_birth")
    val dateOfBirth: Any,
    @SerializedName("deleted_at")
    val deletedAt: Any,
    @SerializedName("department_id")
    val departmentId: Any,
    @SerializedName("dr_treatment_hrs")
    val drTreatmentHrs: Any,
    @SerializedName("duty_type_id")
    val dutyTypeId: Any,
    @SerializedName("email")
    val email: String,
    @SerializedName("email_verified_at")
    val emailVerifiedAt: Any,
    @SerializedName("emergency_address")
    val emergencyAddress: Any,
    @SerializedName("emergency_another_phone")
    val emergencyAnotherPhone: Any,
    @SerializedName("emergency_home_phone")
    val emergencyHomePhone: Any,
    @SerializedName("emergency_person_name")
    val emergencyPersonName: Any,
    @SerializedName("emergency_phone")
    val emergencyPhone: Any,
    @SerializedName("emergency_relationship")
    val emergencyRelationship: Any,
    @SerializedName("emergency_work_phone")
    val emergencyWorkPhone: Any,
    @SerializedName("employee_type_id")
    val employeeTypeId: Int,
    @SerializedName("ethnic_group")
    val ethnicGroup: Any,
    @SerializedName("facility_id")
    val facilityId: Any,
    @SerializedName("family")
    val family: Any,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("first_supervisor_id")
    val firstSupervisorId: Any,
    @SerializedName("frequency_id")
    val frequencyId: Int,
    @SerializedName("gender")
    val gender: Any,
    @SerializedName("gross_salary")
    val grossSalary: Any,
    @SerializedName("hire_date")
    val hireDate: Any,
    @SerializedName("home_email")
    val homeEmail: Any,
    @SerializedName("home_phone")
    val homePhone: Any,
    @SerializedName("id")
    val id: Int,
    @SerializedName("interval")
    val interval: Int,
    @SerializedName("is_email_verified")
    val isEmailVerified: Int,
    @SerializedName("is_phone_verified")
    val isPhoneVerified: Int,
    @SerializedName("is_temp_password_updated")
    val isTempPasswordUpdated: Boolean,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("login_2fa_method")
    val login2faMethod: String,
    @SerializedName("maiden_name")
    val maidenName: Any,
    @SerializedName("marital_status")
    val maritalStatus: Any,
    @SerializedName("medical")
    val medical: Any,
    @SerializedName("middle_name")
    val middleName: Any,
    @SerializedName("monthly_working_hours")
    val monthlyWorkingHours: Any,
    @SerializedName("net_salary")
    val netSalary: Any,
    @SerializedName("new_email_verification_code")
    val newEmailVerificationCode: Any,
    @SerializedName("others_in_benefits")
    val othersInBenefits: Any,
    @SerializedName("pay_frequency_id")
    val payFrequencyId: Any,
    @SerializedName("permissions")
    val permissions: List<String>,
    @SerializedName("phone")
    val phone: Any,
    @SerializedName("phone_verified_at")
    val phoneVerifiedAt: Any,
    @SerializedName("photo")
    val photo: String,
    @SerializedName("photo_url")
    val photoUrl: String,
    @SerializedName("place_of_residence")
    val placeOfResidence: Any,
    @SerializedName("position_id")
    val positionId: Any,
    @SerializedName("rate")
    val rate: Any,
    @SerializedName("rate_type")
    val rateType: Any,
    @SerializedName("reporting_to")
    val reportingTo: Any,
    @SerializedName("roles")
    val roles: List<Role>,
    @SerializedName("second_supervisor_id")
    val secondSupervisorId: Any,
    @SerializedName("status")
    val status: Int,
    @SerializedName("sub_department_id")
    val subDepartmentId: Any,
    @SerializedName("tin_number")
    val tinNumber: Any,
    @SerializedName("transport_allowance")
    val transportAllowance: Any,
    @SerializedName("transportation")
    val transportation: Any,
    @SerializedName("updated_at")
    val updatedAt: String,
    @SerializedName("user_email")
    val userEmail: Any,
    @SerializedName("verification_code")
    val verificationCode: String,
    @SerializedName("week_days")
    val weekDays: List<Int>,
    @SerializedName("weeks")
    val weeks: List<Int>,
    @SerializedName("work_in_city")
    val workInCity: Any,
    @SerializedName("work_permitt")
    val workPermitt: Any,
    @SerializedName("zipcode")
    val zipcode: Any
)