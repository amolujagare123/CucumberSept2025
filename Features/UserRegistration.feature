Feature: all registration pages


  @userReg #
  Scenario: to test the functionality of submit button
    Given I am on user registration page
    When I enter below Data
      | Vishal | vishal@gmail.com | 7676767 | pune |
    And I click on submit button
    Then user should be added


  @userReg10
  Scenario: to test the functionality of submit button for 10-fields form
    Given I am on user registration page - multiple fields form
    When I enter below Data on multiple fields form
      | Vishal | Mishra | vishal@gmail.com | 7676767 | Katraj | pune | Maharastra | 411043 | India | vs1234 |
    And I click on submit button
    Then user should be added


  @userRegMultipleDatasets
  Scenario Outline: to test the functionality of submit button
    Given I am on user registration page
    When I enter <name> , <email> , <phone> , <city>
    And I click on submit button
    Then user should be added
    Examples:
      | name        | email                 | phone      | city      |
      | Rahul Mehta | rahul.mehta@email.com | 9876543210 | Pune      |
      | Priya Shah  | priya.shah@email.com  | 9123456780 | Mumbai    |
      | Arjun Patel | arjun.patel@email.com | 9812345678 | Delhi     |
      | Neha Reddy  | neha.reddy@email.com  | 9988776655 | Hyderabad |
      | Sameer Khan | sameer.khan@email.com | 9090909090 | Bangalore |