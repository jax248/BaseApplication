Feature: Candidate Address Validation - Existing
  Description: The purpose of this feature is to test the Candidate address validation on BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 10. Verify that employee status is New Lead when employee is created by resume parsing and  entered primary or mailing address is of 'US'
    When User creates an employee by resume parsing
    Then In employee overview page, employee status should be 'New Lead'
