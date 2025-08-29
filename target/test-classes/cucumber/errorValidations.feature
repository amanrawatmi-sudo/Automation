@tag
Feature: Error Validations

 @errorValidation
 Scenario Outline:Positive login page error validation
   Given I landed on ecommerce page
   When Logged in with username <name>and password <password>
   Then "Incorrect email or password." message is displayed
   
   Examples:
    |  name                    |  password   |
    |  amanrawatmi@gmail.com   | 1Amshyraw@  |
    