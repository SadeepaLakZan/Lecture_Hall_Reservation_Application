package com.example.lecturehallreservationapplication.util

object Validator {
    fun validateUserId(userId: String): Boolean {
        return userId.length >= 4 && userId.all { it.isLetterOrDigit() }
    }

    fun validatePassword(password: String): Boolean {
        return password.length >= 6
    }

    fun validatePasswordsMatch(pass: String, confirm: String): Boolean {
        return pass == confirm
    }
}
