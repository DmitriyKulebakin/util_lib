package sindat.pet_projects.ytbank.util_lib.dto.payments

data class CreatePaymentRequestDTO(val senderId: Long, val receiverId: Long, val amount: Long)