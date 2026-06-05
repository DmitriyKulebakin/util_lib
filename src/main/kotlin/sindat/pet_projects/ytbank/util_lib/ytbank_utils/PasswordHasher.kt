package sindat.pet_projects.ytbank.util_lib.ytbank_utils

import org.mindrot.jbcrypt.BCrypt

object PasswordHasher {
    fun hashPassword(password: String): String {
        val salt = BCrypt.gensalt(12)
        return BCrypt.hashpw(password, salt)
    }

    fun checkPassword(password: String, hashed: String): Boolean {
        return BCrypt.checkpw(password, hashed)
    }
}