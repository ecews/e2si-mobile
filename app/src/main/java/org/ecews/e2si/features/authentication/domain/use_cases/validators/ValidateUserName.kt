package org.ecews.e2si.features.authentication.domain.use_cases.validators
class ValidateUserName {

    fun execute (username: String): ValidationResult {
        if(username.isBlank())
            return ValidationResult(successful = false, errorMessage = "Username can't be blank")
        /*if(Patterns.EMAIL_ADDRESS.matcher(username).matches())
            return ValidationResult(successful = false, errorMessage = "That's not a valid email")
        */
        return ValidationResult(successful = true)
    }
}