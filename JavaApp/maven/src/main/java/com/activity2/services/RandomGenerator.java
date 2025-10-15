package com.activity2.services;
import java.util.Random;

/**
 * Utility class for generating random ASCII strings
 * Follows Single Responsibility Principle - only handles random generation
 */
public class RandomGenerator {
    private Random random;
    
    public RandomGenerator() {
        this.random = new Random();
    }
    
    public RandomGenerator(long seed) {
        this.random = new Random(seed);
    }
    
    /**
     * Generates a random ASCII string of specified length
     * @param length the length of the string to generate
     * @return random ASCII string
     */
    public String generateRandomASCII(int length) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            char randomChar = (char) (33 + random.nextInt(94)); // ASCII printable chars (33-126)
            result.append(randomChar);
        }
        
        return result.toString();
    }
    
    /**
     * Generates a random ASCII string of default length (3)
     * @return random ASCII string of length 3
     */
    public String generateRandomASCII() {
        return generateRandomASCII(3);
    }
    
    /**
     * Generates a random integer within specified range
     * @param min minimum value (inclusive)
     * @param max maximum value (exclusive)
     * @return random integer
     */
    public int generateRandomInt(int min, int max) {
        return random.nextInt(max - min) + min;
    }
}