Feature: This feature will...
  Background:
    Given I open a browser

  Scenario:
    When I navigate to the home page
    And I enter the following form data:
      | firstName | lastName | email           | gender | dob        | mobile     | hobbies | subject | picture   | address          | city      | state | zip  | comment                         |
      | Tyler     | Holt     | email@email.com | Male   | 06/09/2006 | 0123456789 | Music   | Java    | jeff.png | 12 Street Street | Townville | Scarn | 4475 | I did all of this autonomously! |
    Then I confirm the form is complete