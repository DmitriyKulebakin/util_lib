package sindat.pet_projects.ytbank.util_lib.dto.accounts

import jakarta.validation.constraints.PositiveOrZero

data class ChangeAccountBalanceRequestDTO (
    @PositiveOrZero
    val id: Long,
    val amount: Long //todo zero-check?
)