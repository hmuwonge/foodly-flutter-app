package com.metadent.metadentpatientimageuploader.data.models

import com.metadent.metadentpatientimageuploader.data.remote.response.PatientsDataResponse
import com.metadent.metadentpatientimageuploader.utils.Resource

data class PatientsResults(val result: Resource<PatientsDataResponse>?=null)