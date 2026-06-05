package sindat.pet_projects.ytbank.util_lib.dto.users

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PastOrPresent
import sindat.pet_projects.ytbank.util_lib.shared_obj.Gender
import sindat.pet_projects.ytbank.util_lib.shared_obj.Permission
import java.time.Instant


data class UserDTO(
    var id: Long?,
    @NotNull
    var username: String,
    @NotNull
    var passwordHash: String, // 60-255 hash
    var email: String?,
    @NotNull
    var gender: Gender,
    @PastOrPresent
    var firstSeenDate: Instant?,
    @PastOrPresent
    var lastSeenDate: Instant?,
    var permissionLevel: Permission?,
    var accounts: Set<Long> = mutableSetOf(),
)
