package testdata;

import utilities.RandomUtils;

public class PatchBookingDataFactory {

    private PatchBookingDataFactory() {
    }

    public static String createAdditionalNeed() {

        return RandomUtils.getRandomValue("Dinner", 5);
    }
}