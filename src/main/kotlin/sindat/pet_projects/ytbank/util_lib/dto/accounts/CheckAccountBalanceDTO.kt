package sindat.pet_projects.ytbank.util_lib.dto.accounts

import jakarta.validation.constraints.PositiveOrZero

data class CheckAccountBalanceDTO (
    @PositiveOrZero
    val id: Long
)