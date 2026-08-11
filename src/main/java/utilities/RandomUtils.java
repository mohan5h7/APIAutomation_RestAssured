package utilities;

import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

public class RandomUtils {

    private static final Random RANDOM = new Random();

    public static final String ALPHABETS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    public static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    public static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String NUMBERS = "0123456789";
    public static final String ALPHANUMERIC = ALPHABETS + NUMBERS;

    private RandomUtils() {
    }

    // Generic Random String
    public static String getRandomString(int length, String characters) {

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < length; i++) {

            int index = RANDOM.nextInt(characters.length());

            builder.append(characters.charAt(index));
        }

        return builder.toString();
    }

    // Random Alphabetic (Without Prefix)
    public static String getRandomAlphabetic(int length) {
        return getRandomString(length, ALPHABETS);
    }

    // Random Alphabetic (With Prefix)
    public static String getRandomAlphabetic(String prefix, int length) {
        return prefix + "_" + getRandomString(length, ALPHABETS);
    }

    // Random Lowercase
    public static String getRandomLowercase(int length) {
        return getRandomString(length, LOWERCASE);
    }

    // Random Uppercase
    public static String getRandomUppercase(int length) {
        return getRandomString(length, UPPERCASE);
    }

    // Random Numeric (Without Prefix)
    public static String getRandomNumeric(int length) {
        return getRandomString(length, NUMBERS);
    }

    // Random Numeric (With Prefix)
    public static String getRandomNumeric(String prefix, int length) {
        return prefix + "_" + getRandomString(length, NUMBERS);
    }

    // Random AlphaNumeric (Without Prefix)
    public static String getRandomAlphaNumeric(int length) {
        return getRandomString(length, ALPHANUMERIC);
    }

    // Random AlphaNumeric (With Prefix)
    public static String getRandomAlphaNumeric(String prefix, int length) {
        return prefix + "_" + getRandomString(length, ALPHANUMERIC);
    }

    // Random Integer
    public static int getRandomNumber(int min, int max) {
        return RANDOM.nextInt(max - min + 1) + min;
    }

    // Random Boolean
    public static boolean getRandomBoolean() {
        return RANDOM.nextBoolean();
    }

   // Current Date
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    // Random Past Date
    public static LocalDate getRandomPastDate(int minDays, int maxDays) {

        int days = getRandomNumber(minDays, maxDays);

        return LocalDate.now().minusDays(days);
    }

    // Random Future Date
    public static LocalDate getRandomFutureDate(int minDays, int maxDays) {

        int days = getRandomNumber(minDays, maxDays);

        return LocalDate.now().plusDays(days);
    }
    // Random UUID
    public static String getRandomUUID() {
        return UUID.randomUUID().toString();
    }

    // Random Value from List
    public static String getRandomValue(String... values) {

        int index = RANDOM.nextInt(values.length);

        return values[index];
    }

    // Random Value with Prefix 
    public static String getRandomValue(String prefix, int length) {
        return prefix + "_" + getRandomAlphabetic(length);
    }

}