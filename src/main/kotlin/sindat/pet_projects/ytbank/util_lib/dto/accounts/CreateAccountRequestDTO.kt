package sindat.pet_projects.ytbank.util_lib.dto.accounts

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero

data class CreateAccountRequestDTO(
    @PositiveOrZero @NotNull val ownerId: Long
)