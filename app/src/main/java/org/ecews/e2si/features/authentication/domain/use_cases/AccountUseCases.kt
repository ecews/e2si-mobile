package org.ecews.e2si.features.authentication.domain.use_cases

import org.ecews.e2si.features.authentication.domain.use_cases.validators.ValidatePassword
import org.ecews.e2si.features.authentication.domain.use_cases.validators.ValidateUserName

data class AccountUseCases(
    val validatePassword: ValidatePassword,
    val validateUserName: ValidateUserName,
    val deleteAccount: DeleteAccount,
    val insertAccount: AddEditAccount,
    val getAccountById: GetAccountById
)
