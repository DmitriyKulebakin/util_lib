package sindat.pet_projects.ytbank.util_lib.events

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "status")
@JsonSubTypes(
    JsonSubTypes.Type(value = WithdrawalEvent.Success::class, name = "SUCCESS"),
    JsonSubTypes.Type(value = WithdrawalEvent.Error::class, name = "ERROR")
)
sealed class WithdrawalEvent(
) : SimpleEvent() {

    data class Success(
        override val paymentId: Long,
        override val accountId: Long,
        val amount: Long,
    ) : WithdrawalEvent()

    data class Error(
        override val paymentId: Long,
        override val accountId: Long,
        val errorCode: Int,
        val errorMessage: String
    ) : WithdrawalEvent()
}