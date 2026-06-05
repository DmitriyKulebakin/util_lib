package sindat.pet_projects.ytbank.util_lib.events

abstract class SimpleEvent {
    abstract val paymentId: Long
    abstract val accountId: Long
}