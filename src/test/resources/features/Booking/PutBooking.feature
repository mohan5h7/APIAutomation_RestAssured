Feature: Update Booking

  Scenario: Update booking successfully

    Given an existing booking is available for update
    When the user updates the booking
    Then the booking should be updated successfully
    And the booking additional needs should be updated


  Scenario: Update booking with invalid booking id

    Given an invalid booking id is provided for update
    When the user updates the booking with invalid id
    Then the booking should not be updated