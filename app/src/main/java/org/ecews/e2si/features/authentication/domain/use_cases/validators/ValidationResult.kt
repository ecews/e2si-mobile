package org.ecews.e2si.features.authentication.domain.use_cases.validators

data class ValidationResult(
    val successful: Boolean,
    val errorMessage: String? = null
)
