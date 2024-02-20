Feature: Job Refusal Workflows
  Description: The purpose of this feature is to test the Job Refusal scenarios

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 7. Validation of Save Excel button on Job Refusal page for Employee having existing Job Refusal data
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Enter all mandatory details in job refusal page and click on OK button
    Then Job refusal record is created
    And User searches created employee by name and open employee
    And Download all records in excel for job refusal
    Then Contents of the existing Refusal records are exported as a excel file
