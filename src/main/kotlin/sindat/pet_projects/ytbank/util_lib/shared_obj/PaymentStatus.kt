package sindat.pet_projects.ytbank.util_lib.shared_obj

enum class PaymentStatus {
    CREATED,
    WITHDRAWAL_PENDING,
    WITHDRAWAL_COMPLETED,
    WITHDRAWAL_FAILED,
    DEPOSIT_PENDING,
    DEPOSIT_COMPLETED,
    DEPOSIT_FAILED,
    REFUND_CREATED,
    REFUND_PENDING,
    REFUND_FAILED,
    COMPLETED,
    CANCELLED
}