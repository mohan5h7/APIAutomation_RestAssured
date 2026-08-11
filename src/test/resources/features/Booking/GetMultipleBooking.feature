Feature: Get Multiple Booking APIs

  Scenario: Get all bookings successfully
    When the user gets all bookings
    Then all bookings should be retrieved successfully

  Scenario: Get bookings with invalid booking id
    Given an invalid booking id is provided for multiple bookings
    Then the user gets multiple bookings with invalid id
    Then the booking should not be found in multiple booking test