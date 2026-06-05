package sindat.pet_projects.ytbank.util_lib.dto.commands

abstract class AbstractMoneyTransferCommand {
    abstract val paymentId: Long
    abstract val amount: Long
    abstract val accountId: Long
}