Feature: Authentication API

  Scenario: Generate Authentication Token

    Given a valid authentication request
    When the user generates the authentication token
    Then the token should be generated successfully
    And the token should be stored