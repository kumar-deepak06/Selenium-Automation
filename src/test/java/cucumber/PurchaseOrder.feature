
@tag
Feature: Purchase the order from e-commerce website
 
  Background:
  Given I landed on ecommerce page 
  @Regression
  Scenario: Positive test of submitting the order
    Given Logged in with <name> and password <Password>
   
    When I add product <productname> to cart
    And checkout <productname> and submit the order
   
    Then "Thankyou for the order." message is displayed on the confirmation page


 
    Examples: 
      | name             | Password     |    productname      |
      | deepak@gmail.com |   Deep@2486  |       ZARA COAT 3   |
     
