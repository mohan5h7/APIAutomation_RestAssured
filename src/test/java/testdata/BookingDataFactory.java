package testdata;

import java.time.LocalDate;

import pojo.booking.BookingDates;
import pojo.booking.BookingRequest;
import utilities.RandomUtils;

public class BookingDataFactory {

	private BookingDataFactory() {
	}

	public static BookingRequest createBookingRequest() {

		BookingRequest request = new BookingRequest();

		request.setFirstname(RandomUtils.getRandomAlphabetic("Mohan", 6));
		request.setLastname(RandomUtils.getRandomAlphabetic("Kumar", 6));

		request.setTotalprice(RandomUtils.getRandomNumber(1000, 10000));

		request.setDepositpaid(RandomUtils.getRandomBoolean());

		LocalDate checkIn = RandomUtils.getRandomFutureDate(1, 10);

		LocalDate checkOut = checkIn.plusDays(RandomUtils.getRandomNumber(1, 5));

		BookingDates bookingDates = new BookingDates();

		bookingDates.setCheckin(checkIn.toString());
		bookingDates.setCheckout(checkOut.toString());

		request.setBookingdates(bookingDates);

		request.setAdditionalneeds(RandomUtils.getRandomValue("Lunch", 5));

		return request;
	}

}