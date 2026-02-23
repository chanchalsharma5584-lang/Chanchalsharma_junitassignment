package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {
    private final PasswordValidator validator = new PasswordValidator();

    // 1️⃣ Valid password should pass
    @Test
    void validPasswordPasses() {
        assertTrue(validator.isValid("Strong1@"));
    }

    // 2️⃣ Password shorter than 8 characters should fail
    @Test
    void shortPasswordFails() {
        assertFalse(validator.isValid("S1@a"));
    }

    // 3️⃣ Password without uppercase should fail
    @Test
    void noUppercaseFails() {
        assertFalse(validator.isValid("weakpass1@"));
    }

    // 4️⃣ Password without digit should fail
    @Test
    void noDigitFails() {
        assertFalse(validator.isValid("WeakPass@"));
    }

    // 5️⃣ Password without special character should fail
    @Test
    void noSpecialCharacterFails() {
        assertFalse(validator.isValid("WeakPass1"));
    }

}