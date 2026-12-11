@home
Feature: demoqa home page
As a visitor
I want to see and use the home page
So that I can reach the different practice areas

  Background:
    Given I am on the demoqa home page

  @smoke
  Scenario: Home page shows all categories
    Then the home page should show 6 categories
    And the home page should list the categories:
    | Elements                |
    | Forms                   |
    | Alerts, Frame & Windows |
    | Widgets                 |
    | Interactions            |
    | Book Store Application  |

  Scenario: Header, banner and footer are displayed
    Then the site logo should be displayed
    And the training banner should be displayed
    And the banner alt text should be "Selenium Online Training"
    And the footer should contain "TOOLSQA.COM"
    

  Scenario Outline: Each category card links to and opens its page
    Then the "<category>" category should link to "<path>"
    When I open the "<category>" category
    Then I should be navigated to a URL containing "<path>"

    Examples:
      | category                | path          |
      | Elements                | /elements     |
      | Forms                   | /forms        |
      | Alerts, Frame & Windows | /alertsWindows |
      | Widgets                 | /widgets      |
      | Interactions            | /interaction  |
      | Book Store Application  | /books        |
