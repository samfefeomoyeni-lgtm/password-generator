package com.emma.passwordgenerator;

import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{}|;:,.<>/?";
    
    private final SecureRandom random = new SecureRandom();

    public String generate(GeneratorOptions options) {
        if (options.getLength() <= 0) {
            throw new IllegalArgumentException("Password length must be greater than 0");
        }
        
        if (!options.isIncludeUppercase() && !options.isIncludeLowercase() && 
            !options.isIncludeNumbers() && !options.isIncludeSymbols()) {
            throw new IllegalArgumentException("At least one character set must be selected");
        }

        StringBuilder characterPool = new StringBuilder();
        StringBuilder password = new StringBuilder();

        if (options.isIncludeUppercase()) {
            characterPool.append(UPPERCASE);
            password.append(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }
        if (options.isIncludeLowercase()) {
            characterPool.append(LOWERCASE);
            password.append(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }
        if (options.isIncludeNumbers()) {
            characterPool.append(NUMBERS);
            password.append(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
        }
        if (options.isIncludeSymbols()) {
            characterPool.append(SYMBOLS);
            password.append(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
        }

        // Fill the rest of the password length
        String poolString = characterPool.toString();
        while (password.length() < options.getLength()) {
            int index = random.nextInt(poolString.length());
            password.append(poolString.charAt(index));
        }

        // Shuffle the generated password to avoid predictable patterns
        return shuffleString(password.toString());
    }

    private String shuffleString(String input) {
        char[] characters = input.toCharArray();
        for (int i = 0; i < characters.length; i++) {
            int randomIndex = random.nextInt(characters.length);
            char temp = characters[i];
            characters[i] = characters[randomIndex];
            characters[randomIndex] = temp;
        }
        return new String(characters);
    }
}
