
@tag
Feature: Login Error Validation message
 
  
  @Error
  Scenario: Negative test of login to the applicaiton
    Given I landed on ecommerce page 
    When Logged in with <name> and password <Password>
    Then "Incorrect email1 or password." error message is displayed


    Examples: 
      | name             | Password     |    productname      |
      | deepak@gmail.com |   Deep@24863  |       ZARA COAT 3   |
     
