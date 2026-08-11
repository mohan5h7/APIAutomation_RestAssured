Feature: Get Booking

  Scenario: Get booking with valid booking id

    Given an existing booking is available
    When the user gets the booking
    Then the booking should be retrieved successfully
    And the booking details should match the created booking


  Scenario: Get booking with invalid booking id

    Given an invalid booking id is provided
    When the user gets the booking with invalid id
    Then the booking should not be found