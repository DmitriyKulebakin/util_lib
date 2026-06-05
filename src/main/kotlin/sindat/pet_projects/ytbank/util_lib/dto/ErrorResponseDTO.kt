package sindat.pet_projects.ytbank.util_lib.dto

import java.time.LocalDateTime

data class ErrorResponseDTO(
    val message: String?,
    val detailedMessage: String?,
    val errorTime: LocalDateTime?
)