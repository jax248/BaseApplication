Feature: Text Kernel PR&S
  Description: This feature is to test all the UI related functionalities for Text Kernel

  Scenario: 1.Verify Job Search Functionality and validate Fields
    Given A 'standard' user is logged into Bullhorn
    And Navigates to Text kernel market place page
    Then Filters for job search should work as expected
    And User validates auto suggestion for job titles on search bar
    And User validate all the fields and labels which are supposed to be displayed for Job Search Page
