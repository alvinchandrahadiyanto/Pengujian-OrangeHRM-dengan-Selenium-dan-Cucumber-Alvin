Feature: Login

  Scenario: Successful login
    Given I am on the login page
    When I enter username "Admin"
    And I enter password "admin123"
    And I click login button
    Then I successfully login and get "Dashboard"