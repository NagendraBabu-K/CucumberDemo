Feature: User Login

  Scenario: Successful Login
    Given the user is on the nopCommerce login page
    When the user enters valid credentials (username: "nagendratest@gmail.com", password: "test@1234")
    And the user clicks on the Login button
    Then the user should be redirected to the My Account page
    And the user clicks on the Logout link
