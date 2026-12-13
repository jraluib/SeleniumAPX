@login
Feature: Register
  As a user I will register to the system


  Background:
    Given I open the application and go to register page

  @smoke
  Scenario: Successful register
    When I register with firstname "tomsmith" and lastname "SuperSecretPassword!"
      And I enter my gender as "male"
      And I enter my email address "sam@yahoo.com" and mobile number "9123456780"
      And I set my date of birth "01/01/1800"
      And I enter subject "Maths"
      And I select hobby "Sports"
      And I upload picture "src/test/resources/testdata/sample.png"
      And I enter current address "123 Main Street"
      And I select state "NCR" and city "Delhi"
      And I submit the registration form
    Then the registration should be successful
    And the confirmation title should be "Thanks for submitting the form"
    And the confirmation modal should show:
    | Student Name   | tomsmith SuperSecretPassword!        |
    | Student Email  | sam@yahoo.com                        |
    | Gender         | Male                                 |
    | Mobile         | 9876543210                           |
    | Date of Birth  | 01 January,1800                      |
    | Subjects       | Maths                                |
    | Hobbies        | Sports                               |
    | Picture        | sample.png                           |
    | Address        | 123 Main Street                      |
    | State and City | NCR Delhi                            |

  @negative
  Scenario: Negative
    When I register with firstname "tomsmith" and lastname "SuperSecretPassword!"
    And I enter my gender as "sampe"
    And I enter my email address "sam@yahoo" and mobile number "1211332"
    And I set my date of birth "01/01/1800"
    And I enter subject "Maths"
    And I select hobby "Sports"
    And I upload picture "src/test/resources/testdata/sample.png"
    And I enter current address "123 Main Street"
    And I select state "NCR" and city "Delhi"
    And I submit the registration form
    Then the registration should not be successful



  @regression
  Scenario Outline: Different Profiles
    When I register with firstname "<firstName>" and lastname "<lastName>"
    And I enter my gender as "<gender>"
    And I enter my email address "<email>" and mobile number "<mobile>"
    And I set my date of birth "<dob>"
    And I enter subject "<subject>"
    And I select hobby "<hobby>"
    And I enter current address "<address>"
    And I select state "<state>" and city "<city>"
    And I submit the registration form
    Then the registration should be successful
    And the confirmation title should be "Thanks for submitting the form"
    And the confirmation modal should show:
    | Student Name   | <firstName> <lastName> |
    | Student Email  | <email>                       |
    | Gender         | <gender>                                |

    Examples:
      | firstName | lastName | email                | gender | mobile     | dob         | subject | hobby   | address        | state   | city   |
      | Jane      | Doe      | jane.doe@example.com | Female | 9123456780 | 20 Jul 1998 | English | Music   | 45 Park Avenue | Haryana | Karnal |
      | Alex      | Lee      | alex.lee@example.com | Other  | 9988776655 | 01 Jan 2000 | Physics | Reading | 7 Lake Road    | NCR     | Noida  |

