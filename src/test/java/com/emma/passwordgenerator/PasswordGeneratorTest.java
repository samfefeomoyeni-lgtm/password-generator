package com.emma.passwordgenerator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordGeneratorTest {

    private PasswordGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new PasswordGenerator();
    }

    @Test
    void testPasswordLength() {
        GeneratorOptions options = new GeneratorOptions(16, true, true, true, true);
        String password = generator.generate(options);
        assertEquals(16, password.length());
    }

    @Test
    void testOnlyUppercase() {
        GeneratorOptions options = new GeneratorOptions(10, true, false, false, false);
        String password = generator.generate(options);
        assertTrue(password.matches("[A-Z]+"));
    }

    @Test
    void testOnlyLowercase() {
        GeneratorOptions options = new GeneratorOptions(10, false, true, false, false);
        String password = generator.generate(options);
        assertTrue(password.matches("[a-z]+"));
    }

    @Test
    void testOnlyNumbers() {
        GeneratorOptions options = new GeneratorOptions(10, false, false, true, false);
        String password = generator.generate(options);
        assertTrue(password.matches("[0-9]+"));
    }

    @Test
    void testZeroLengthThrowsException() {
        GeneratorOptions options = new GeneratorOptions(0, true, true, true, true);
        assertThrows(IllegalArgumentException.class, () -> generator.generate(options));
    }

    @Test
    void testNoCharacterSetThrowsException() {
        GeneratorOptions options = new GeneratorOptions(10, false, false, false, false);
        assertThrows(IllegalArgumentException.class, () -> generator.generate(options));
    }
}
