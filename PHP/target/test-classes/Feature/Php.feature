Feature: PHPTravel Application End to End Flow

Background:
    Given User launches the browser
    And User navigates to PHPTravel
    When User logs in with email and password
    Then User should be redirected to HomePage

Scenario: Verify user login successfully
    Then User verifies dashboard is displayed