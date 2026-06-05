package sindat.pet_projects.ytbank.util_lib.events

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "status")
@JsonSubTypes(
    JsonSubTypes.Type(value = DepositEvent.Success::class, name = "SUCCESS"),
    JsonSubTypes.Type(value = DepositEvent.Error::class, name = "ERROR")
)
sealed class DepositEvent(
) : SimpleEvent() {
    data class Success(
        override val paymentId: Long,
        override val accountId: Long,
        val amount: Long,

        ) : DepositEvent()

    data class Error(
        override val paymentId: Long,
        override val accountId: Long,
        val errorCode: Int,
        val errorMessage: String
    ) : DepositEvent()
}