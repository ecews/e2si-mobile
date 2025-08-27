package org.ecews.e2si.features.authentication.domain.use_cases.validators
class ValidatePassword {
    fun execute (password: String): ValidationResult {
        if(password.isBlank())
            return ValidationResult(successful = false, errorMessage = "Password can't be blank")

        return ValidationResult(successful = true)
    }
}

