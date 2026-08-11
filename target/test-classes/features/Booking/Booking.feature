Feature: Create Booking

  Scenario: Create booking successfully

    Given a valid booking request
    When the user creates a booking
    Then the booking should be created successfully
    And the booking id should be stored


  Scenario: Create booking with invalid data

    Given an empty booking request is provided
    When the user creates a booking with invalid data
    Then the booking should not be created