@tag
Feature: Purchase the order

Background:
Given I landed on ecommerce page

 @regression
 Scenario Outline:Positive test for submitting the order
   Given Logged in with username <name>and password <password>
   When I add prdocut <productName>in cart
   And  Checkout <productName> and submit the order
   Then Verify "THANKYOU FOR THE ORDER." is displayed on confirmation page
   
   Examples:
    |  name                    |  password     |  productName  |
    |  amanrawatmi@gmail.com   | 1Amshyrawat@  |  ZARA COAT 3  |
    