Feature: Patch Booking

  Scenario: Patch booking successfully

    Given an existing booking is available for patch
    When the user patches the booking
    Then the booking should be patched successfully
    And the booking additional needs should be patched


  Scenario: Patch booking with invalid booking id

    Given an invalid booking id is provided for patch
    When the user patches the booking with invalid id
    Then the booking should not be patched