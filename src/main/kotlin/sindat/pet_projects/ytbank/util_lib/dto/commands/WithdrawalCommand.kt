package sindat.pet_projects.ytbank.util_lib.dto.commands

data class WithdrawalCommand(
    override val paymentId: Long,
    override val accountId: Long,
    override val amount: Long
) : AbstractMoneyTransferCommand()