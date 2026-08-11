package testdata;

import utilities.RandomUtils;

public class PutBookingDataFactory {

    private PutBookingDataFactory() {
    }

    public static String createAdditionalNeed() {

        return RandomUtils.getRandomValue("Breakfast", 5);
    }
}