package sindat.pet_projects.ytbank.util_lib.dto.payments

import sindat.pet_projects.ytbank.util_lib.shared_obj.PaymentStatus
import java.time.Instant
import java.time.LocalDateTime

data class PaymentDTO(
    val id: Long?,
    val senderId: Long,
    val receiverId: Long,
    val amount: Long,
    val status: PaymentStatus,
    val createdAt: Instant
)