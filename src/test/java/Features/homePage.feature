Feature: Homepage check
  As a registered user I want to login to Ndosi's main page so I can access my learning material

  Background:
    Given the user is on the login page

  Scenario Outline: Successful login with valid credentials
    When the user enters valid email <email>
    And the user enters valid password <password>
    And the user clicks the login button
    Then the user is successfully logged in

    Examples:
      | email             | password    |
      | seritej@gmail.com | Jules88082@ |