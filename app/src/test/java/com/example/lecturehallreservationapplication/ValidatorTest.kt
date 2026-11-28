package com.example.lecturehallreservationapplication

import com.example.lecturehallreservationapplication.util.SecurityUtil
import com.example.lecturehallreservationapplication.util.Validator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorTest {

    @Test
    fun testUserIdValidation() {
        assertTrue(Validator.validateUserId("user123"))
        assertFalse(Validator.validateUserId("usr"))
        assertFalse(Validator.validateUserId("us@r"))
    }

    @Test
    fun testPasswordValidation() {
        assertTrue(Validator.validatePassword("secure123"))
        assertFalse(Validator.validatePassword("12345"))
    }

    @Test
    fun testPasswordsMatch() {
        assertTrue(Validator.validatePasswordsMatch("password123", "password123"))
        assertFalse(Validator.validatePasswordsMatch("password123", "different"))
    }

    @Test
    fun testSha256Hashing() {
        val hash = SecurityUtil.sha256("test")
        assertEquals(64, hash.length)
        assertEquals(SecurityUtil.sha256("test"), hash)
    }
}
