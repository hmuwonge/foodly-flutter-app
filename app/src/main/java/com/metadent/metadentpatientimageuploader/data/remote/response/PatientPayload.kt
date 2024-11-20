package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class PatientPayload(
    @SerializedName("access_portal")
    val accessPortal: Boolean,
    @SerializedName("account_number_iban")
    val accountNumberIban: Any,
    @SerializedName("account_status")
    val accountStatus: Any,
    @SerializedName("account_status_reason")
    val accountStatusReason: Any,
    @SerializedName("account_status_reason_text")
    val accountStatusReasonText: Any,
    @SerializedName("additional_insurance")
    val additionalInsurance: Any,
    @SerializedName("additional_insurance_policy_no")
    val additionalInsurancePolicyNo: Any,
    @SerializedName("additional_insurance_type")
    val additionalInsuranceType: Any,
    @SerializedName("additional_insurance_uzovi_code")
    val additionalInsuranceUzoviCode: Any,
    @SerializedName("additional_number")
    val additionalNumber: Any,
    @SerializedName("address")
    val address: Any,
    @SerializedName("agb")
    val agb: String,
    @SerializedName("agb_code")
    val agbCode: String,
    @SerializedName("agb_number")
    val agbNumber: String,
    @SerializedName("any_extra_time")
    val anyExtraTime: Any,
    @SerializedName("approved")
    val approved: Boolean,
    @SerializedName("asa_qns_date")
    val asaQnsDate: Any,
    @SerializedName("automated_payment")
    val automatedPayment: Boolean,
    @SerializedName("automatic_payment_type")
    val automaticPaymentType: Any,
    @SerializedName("BSN")
    val bSN: Any,
    @SerializedName("birth_date")
    val birthDate: String,
    @SerializedName("branch_id")
    val branchId: Int,
    @SerializedName("branch_name")
    val branchName: BranchName,
    @SerializedName("C90_check")
    val c90Check: Int,
    @SerializedName("citizen_service_number")
    val citizenServiceNumber: Any,
    @SerializedName("city")
    val city: Any,
    @SerializedName("confirm_dentist_visit")
    val confirmDentistVisit: Boolean,
    @SerializedName("confirm_mouth_hygienist_visit")
    val confirmMouthHygienistVisit: Boolean,
    @SerializedName("confirm_orthodontist_visit")
    val confirmOrthodontistVisit: Boolean,
    @SerializedName("confirm_preventive_assistant_visit")
    val confirmPreventiveAssistantVisit: Boolean,
    @SerializedName("country")
    val country: String,
    @SerializedName("country_code")
    val countryCode: String,
    @SerializedName("country_of_birth")
    val countryOfBirth: String,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("current_chart")
    val currentChart: Any,
    @SerializedName("customer_in_arrears")
    val customerInArrears: Boolean,
    @SerializedName("date_of_death")
    val dateOfDeath: Any,
    @SerializedName("date_of_first_treatment")
    val dateOfFirstTreatment: Any,
    @SerializedName("date_of_last_treatment")
    val dateOfLastTreatment: Any,
    @SerializedName("deactivation_date")
    val deactivationDate: Any,
    @SerializedName("debtor_responsible")
    val debtorResponsible: Any,
    @SerializedName("defaulter")
    val defaulter: Boolean,
    @SerializedName("deleted_at")
    val deletedAt: Any,
    @SerializedName("dentist")
    val dentist: Any,
    @SerializedName("do_not_receive_email_declarations")
    val doNotReceiveEmailDeclarations: Boolean,
    @SerializedName("do_not_receive_emails")
    val doNotReceiveEmails: Boolean,
    @SerializedName("do_not_send_declaration_to_insurance_company")
    val doNotSendDeclarationToInsuranceCompany: Boolean,
    @SerializedName("document_directory")
    val documentDirectory: Any,
    @SerializedName("document_number")
    val documentNumber: Any,
    @SerializedName("document_type")
    val documentType: Any,
    @SerializedName("email")
    val email: Any,
    @SerializedName("email_salutation")
    val emailSalutation: Any,
    @SerializedName("ext")
    val ext: Any,
    @SerializedName("facility_id")
    val facilityId: Any,
    @SerializedName("fill_if_not_filled")
    val fillIfNotFilled: Any,
    @SerializedName("first_letter_of")
    val firstLetterOf: Any,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("fm_email")
    val fmEmail: Any,
    @SerializedName("fm_name")
    val fmName: Any,
    @SerializedName("fm_phone_number")
    val fmPhoneNumber: Any,
    @SerializedName("fm_relationship")
    val fmRelationship: Any,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("general_practitioner")
    val generalPractitioner: Any,
    @SerializedName("general_practitioner_pharmacy")
    val generalPractitionerPharmacy: Any,
    @SerializedName("google_access_token")
    val googleAccessToken: Any,
    @SerializedName("gp_code")
    val gpCode: Any,
    @SerializedName("guardian_address")
    val guardianAddress: Any,
    @SerializedName("guardian_email")
    val guardianEmail: Any,
    @SerializedName("guardian_name")
    val guardianName: Any,
    @SerializedName("guardian_phone")
    val guardianPhone: Any,
    @SerializedName("guardian_type")
    val guardianType: Any,
    @SerializedName("home_address")
    val homeAddress: Any,
    @SerializedName("home_phone")
    val homePhone: Any,
    @SerializedName("house_number")
    val houseNumber: Any,
    @SerializedName("id")
    val id: Int,
    @SerializedName("image")
    val image: Any,
    @SerializedName("insurance_from_date")
    val insuranceFromDate: Any,
    @SerializedName("insurance_policy_number")
    val insurancePolicyNumber: Any,
    @SerializedName("insurance_type")
    val insuranceType: Any,
    @SerializedName("insurance_uzovi_code")
    val insuranceUzoviCode: String,
    @SerializedName("insured_number")
    val insuredNumber: Any,
    @SerializedName("invoice_mail")
    val invoiceMail: Any,
    @SerializedName("is_disabled")
    val isDisabled: Boolean,
    @SerializedName("is_serving")
    val isServing: Boolean,
    @SerializedName("is_zadarma")
    val isZadarma: Int,
    @SerializedName("landline_phone")
    val landlinePhone: Any,
    @SerializedName("language")
    val language: Any,
    @SerializedName("last_dentist_recall")
    val lastDentistRecall: Any,
    @SerializedName("last_mouth_hygienist_recall")
    val lastMouthHygienistRecall: Any,
    @SerializedName("last_name")
    val lastName: String,
    @SerializedName("last_name_of_partner")
    val lastNameOfPartner: String,
    @SerializedName("last_orthodontist_recall")
    val lastOrthodontistRecall: Any,
    @SerializedName("last_preventive_assistant_recall")
    val lastPreventiveAssistantRecall: Any,
    @SerializedName("last_recall_date")
    val lastRecallDate: Any,
    @SerializedName("main_doctor_id")
    val mainDoctorId: Any,
    @SerializedName("marital_status")
    val maritalStatus: String,
    @SerializedName("middle_name")
    val middleName: Any,
    @SerializedName("mobile_number")
    val mobileNumber: Any,
    @SerializedName("mouth_hygienist")
    val mouthHygienist: Any,
    @SerializedName("nationality")
    val nationality: String,
    @SerializedName("next_dentist_visit")
    val nextDentistVisit: Any,
    @SerializedName("next_mouth_hygienist_visit")
    val nextMouthHygienistVisit: Any,
    @SerializedName("next_orthodontist_visit")
    val nextOrthodontistVisit: Any,
    @SerializedName("next_preventive_assistant_visit")
    val nextPreventiveAssistantVisit: Any,
    @SerializedName("no_appointment_creation")
    val noAppointmentCreation: Boolean,
    @SerializedName("no_insurance_claims")
    val noInsuranceClaims: Boolean,
    @SerializedName("no_payment_reminder")
    val noPaymentReminder: Boolean,
    @SerializedName("nok_email")
    val nokEmail: Any,
    @SerializedName("nok_name")
    val nokName: Any,
    @SerializedName("nok_phone_number")
    val nokPhoneNumber: Any,
    @SerializedName("notes")
    val notes: Any,
    @SerializedName("occupation")
    val occupation: Any,
    @SerializedName("orthodontist")
    val orthodontist: Any,
    @SerializedName("passant")
    val passant: Int,
    @SerializedName("patient_insurer")
    val patientInsurer: Any,
    @SerializedName("patient_phone")
    val patientPhone: String,
    @SerializedName("photo")
    val photo: Any,
    @SerializedName("place_of_birth")
    val placeOfBirth: Any,
    @SerializedName("postalcode")
    val postalcode: Any,
    @SerializedName("pps_date")
    val ppsDate: Any,
    @SerializedName("ppspp_date")
    val ppsppDate: Any,
    @SerializedName("ppspp_score_four_quadrants")
    val ppsppScoreFourQuadrants: String,
    @SerializedName("ppspp_total_score")
    val ppsppTotalScore: String,
    @SerializedName("preferred_appointment_time")
    val preferredAppointmentTime: Any,
    @SerializedName("preventive_assistant")
    val preventiveAssistant: Any,
    @SerializedName("private_mail")
    val privateMail: Any,
    @SerializedName("profession")
    val profession: Any,
    @SerializedName("province")
    val province: Any,
    @SerializedName("reason_for_archiving")
    val reasonForArchiving: Any,
    @SerializedName("recall_dentist_duration")
    val recallDentistDuration: Any,
    @SerializedName("recall_mouth_hygienist_duration")
    val recallMouthHygienistDuration: Any,
    @SerializedName("recall_orthodontist_duration")
    val recallOrthodontistDuration: Any,
    @SerializedName("recall_preventive_assistant_duration")
    val recallPreventiveAssistantDuration: Any,
    @SerializedName("receive_newsletters")
    val receiveNewsletters: Boolean,
    @SerializedName("receive_physical_mails")
    val receivePhysicalMails: Boolean,
    @SerializedName("receive_sms")
    val receiveSms: Boolean,
    @SerializedName("receive_system_emails")
    val receiveSystemEmails: Boolean,
    @SerializedName("reference_date")
    val referenceDate: Any,
    @SerializedName("referred_by")
    val referredBy: Any,
    @SerializedName("referree_email")
    val referreeEmail: Any,
    @SerializedName("referree_phone")
    val referreePhone: Any,
    @SerializedName("region")
    val region: Any,
    @SerializedName("reviews")
    val reviews: Any,
    @SerializedName("secondary_doctor_id")
    val secondaryDoctorId: Any,
    @SerializedName("secondary_email")
    val secondaryEmail: Any,
    @SerializedName("secondary_phone")
    val secondaryPhone: Any,
    @SerializedName("secret_number")
    val secretNumber: Any,
    @SerializedName("self_registration")
    val selfRegistration: Boolean,
    @SerializedName("send_direct_invoice_to_patient")
    val sendDirectInvoiceToPatient: Boolean,
    @SerializedName("state")
    val state: Any,
    @SerializedName("street")
    val street: Any,
    @SerializedName("title")
    val title: Any,
    @SerializedName("total_outstanding_invoice")
    val totalOutstandingInvoice: String,
    @SerializedName("total_outstanding_personal_amt")
    val totalOutstandingPersonalAmt: String,
    @SerializedName("unique_identifier")
    val uniqueIdentifier: String,
    @SerializedName("updated_at")
    val updatedAt: String,
    @SerializedName("WIZ")
    val wIZ: Any,
    @SerializedName("WLZ")
    val wLZ: String,
    @SerializedName("work_mail")
    val workMail: Any,
    @SerializedName("work_number")
    val workNumber: Any
)