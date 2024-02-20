Feature: Onboarding 2.0 Bundle 1- Integration from BH to HRWC
  Description: The purpose of this feature is Integration across Onborading and HRWC

  Background: User is logged In
    Given A 'standard' user of department 'Lauren.Rotondo' is logged into Bullhorn

  Scenario: 1. Verify that not every new Web Apply gets synced to HRWC
    When User searchs the employee who has successfully applied on a job in Adecco USA and is not prescreened in BH
    And User searches for the same employee with employee ID in HRWC
    Then Employee should not be searched in HRWC

  Scenario: 2. Verify Prescreen breadcrumb is lit as green for Employee Type as Employee
    When User creates an employee
    And Select 'Add Note' action in employee overview page
    And Select Prescreen value in action field and enters value in notes field on Add Note page
    And Clicks on Save
    Then Prescreen breadcrumb should lit as green with a tick on employee overview page
    But No note should be added related to HRWC on employee notes page

  Scenario: 3. Verify prescreened employee is integrated to HRWC
    When User creates an employee in BH and is prescreened
    And User searches for the same employee with employee ID in HRWC
    Then Employee should be searched successfully in HRWC

  Scenario: 4. Verify fields of employee synced to HRWC
    When User creates an employee in BH and is prescreened
    And User searches for the same employee with employee ID in HRWC
    Then Employee Name,PhoneNumber,Address,Birthdate should match in HRWC
    But SSN should not sync in HRWC

  Scenario: 5. Verify prescreened Web applicant employee from Adecco USA synced to HRWC
    When User searchs the employee who has successfully applied on a job in Adecco USA and is prescreened in BH
    And User searches for the same employee with employee ID in HRWC
    Then Employee should be searched successfully in HRWC

  Scenario: 6. Employee is getting searched with First Name and Last Name in HRWC
    When User creates an employee in BH and is prescreened
    And User searches employee in HRWC application with First Name and Last Name
    Then Employee should be searched successfully in HRWC

  Scenario: 7. Verify prescreened Subcontractor is not integrated to HRWC
    When User selects a subcontractor employee in BH and is prescreened
    And User searches for the same employee with employee ID in HRWC
    Then Employee should not be searched in HRWC

  Scenario: 8. Duplicate handling of Employee created in BH while integration between BH and HRWC
    When User adds prescreen note to already synced employee in HRWC
    Then Failure Note should be created on the Employee record in BH indicating that Employee record is not created in HRWC portal

  Scenario: 9. Duplicate handling of Web applicant Employee in HRWC for existing email
    When User adds prescreen note to already synced WebApplicant employee in HRWC
    Then Failure Note should be created on the Employee record in BH indicating that Employee record is not created in HRWC portal

  Scenario: 10. Duplicate handling of Web applicant Employee in HRWC which is prescreened twice
    When User adds prescreen note to already synced WebApplicant employee in HRWC
    Then Failure Note should be created on the Employee record in BH indicating that Employee record is not created in HRWC portal

  Scenario: 11. Corporate emails are not allowed to integrate into HRWC
    When User prescreens an employee having corporate email in BH
    And User searches for the same employee with employee ID in HRWC
    Then Employee should not be searched in HRWC
