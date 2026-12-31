Feature: CRM login Page

  @positive @smoke
  Scenario Outline: verify the login with valid credentials
    Given user is on login page
    When user enter the email field "<email>" of user
    And user enter thepassword field "<password>" of user
    And user click on login button
    Then to verify the user navigate to dashboard page

    Examples:
      | email                     | password |
      | ajithprabhakiaq@gmail.com | Mepa@123 |

  @negative
  Scenario Outline: verify the login with invalid credentials
    Given user is on login page
    When user enter the email field "<email>" of user
    And user enter thepassword field "<password>" of user
    And user click on login button
    Then to verify the user remains on login page

    Examples:
      | email                     | password |
      | dummy@gmail.com           | test@123 |
      | 1234567@gmail.com         | @#%*&!   |
      |                           | Mepa@123 |
      | ajithprabhakiaq@gmail.com |          |
      |                           |          |
      | dummysha@yahoo.com        | xyz123   |
