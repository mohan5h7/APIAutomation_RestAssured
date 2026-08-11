Feature: Delete Booking

  Scenario: Delete booking successfully

    Given an existing booking is available for deletion
    When the user deletes the booking
    Then the booking should be deleted successfully


  Scenario: Delete booking with invalid booking id

    Given an invalid booking id is provided for deletion
    When the user deletes the booking with invalid id
    Then the booking should not be deleted