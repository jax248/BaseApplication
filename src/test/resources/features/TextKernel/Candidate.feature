Feature: Text Kernel PR&S
  Description: This feature is to test all the UI related functionalities for Text Kernel

  Scenario: 1.Verify Candidate Search Functionality and validate Fields
    Given A 'standard' user is logged into Bullhorn
    And Navigates to Text kernel market place page
    Then Filters for candidate search should work as expected
    And User is able to view resume of the candidate
    And User is able to compare multiple candidate profile
    And User is able to search candidate on the basis of location and keyword
    And User is able to share project
    And User validates auto suggestion for Skills and competencies on search bar
    And User validate all the fields and labels which are supposed to be displayed for Candidate Search Page

  Scenario: 2.Validate Candidate Inbox Functionality
    Given A 'standard' user is logged into Bullhorn
    And Navigates to Text kernel market place page
    Then User is able to save the search and set email alerts on candidate Inbox tab
    And User validates candidate information after uploading candidate resume
