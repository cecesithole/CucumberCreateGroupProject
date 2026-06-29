@createGroup @Regression
Feature: Create Group

  Scenario Outline: as admin user i want to login to ndosi website
    Given I am on the login page
    And I enter email <email>
    And I enter password <password>
    When I click login button
    Then I should be logged in successfully
    And I click on the logged in user
    And I click on the admin panel
    And I click on the groups tab
    And I click on the create group button
    And I enter group name <groupName>
    And I enter group description <groupDescription>
    And I enter max capacity <maxCapacity>
    And I enter start date <startDate>
    And I enter end date <endDate>
    And I click on the create button
    Then I should see the group created successfully <groupName>
    And I click BackToWebsite button
    And I click on the logged in user again
    And I click logout button
    And I click on the login button again
    And I click SignUpHere button
    And I select group <groupName>
    Then I verify that the group is visible in the list of groups <groupName>


    Examples:
      | email             | password  | groupName     | groupDescription  | maxCapacity | startDate  | endDate    |
      | admin@gmail.com   | @12345678 | CeliweTestGrp | some description  |  65456      |09-06-2026  |09-06-2027  |


