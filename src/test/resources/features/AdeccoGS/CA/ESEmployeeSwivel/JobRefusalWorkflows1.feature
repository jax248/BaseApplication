Feature: Job Refusal Workflows
  Description: The purpose of this feature is to test the Job Refusal scenarios

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Submit a Job Refusal for Employee Type Employee with validation of error messages for required fields
    When User open an employee of type 'T4 (Temporary Employee)' created in Custom match having employee owning office '026501*'
    And Tries to save a job refusal without entering any data
    Then Error message should appear as 'Customer Name Required' in job refusal page
    And Enter value in Customer Name field and save data
    Then Error message should appear as 'Work Location Required' in job refusal page
    And Enter value in Work location field and save data
    Then Error message should appear as 'Bill Code Required OR Job Title Required' in job refusal page
    And Enter value in Job Title/Bill Code field and save data
    Then Error message should appear as 'Rate Required' in job refusal page
    And Enter value in Rate field and save data
    Then Error message should appear as 'Min Rate Required' in job refusal page
    And Enter value in Min Rate field and save data
    Then Error message should appear as 'Assignment Start Date Required' in job refusal page
    And Enter value in Assignment Start Date field and save data
    Then Error message should appear as 'Assignment End Date Required' in job refusal page
    And Enter value in Assignment End Date field and save data
    Then Error message should appear as 'Assignment Offered by Required' in job refusal page
    And Enter value in Assignment Offered by field and save data
    Then Error message should appear as 'Via Required' in job refusal page
    And Enter value in Via field and save data
    Then Error message should appear as 'How Refused Required' in job refusal page
    And Enter value in How Refused field and save data
    Then Error message should appear as 'Refusal Reason Required' in job refusal page
    And Enter value in Job Refusal Reason field and save data
    Then Job refusal record is created

  Scenario: 2. Cancelling a Job Refusal for Employee Type Employee
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Enter all mandatory details in job refusal page and click on Cancel button
    Then Job refusal record is not created

  Scenario: 3. Submit a Job Refusal for Employee Type Subcontractor with CM Emp ID
    When User creates canadian employee of type 'Subcontractor'
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    Then Job refusal page should not be loaded and error message should appear as 'Can\\'t proceed with employee type other than Employee'

  Scenario: 4. Submit a Job Refusal for Employee Type Temporary Employee with no CM Emp ID
    When User open an employee of type 'T4 (Temporary Employee)' not created in Custom match having employee owning office '026501*'
    And Select 'Add Job Refusal' action in employee overview page
    Then Job refusal page should not be loaded and error message should appear as 'Employee profile must be associated with the "CM Emp ID"'

  Scenario: 5. Submit a Job Refusal for Employee Type Subcontractor with no CM Emp ID
    When User open an employee of type 'Subcontractor' not created in Custom match having employee owning office '020129*'
    And Select 'Add Job Refusal' action in employee overview page
    Then Job refusal page should not be loaded and error message should appear as 'Can't proceed with employee type other than Employee'

  Scenario: 8. Customer search functionality on job refusal page in BH
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    And Insert new record
    And Enter at least two characters in customer name dropdown
    Then Customer name will appear in correct format and select any option from drop down

  Scenario: 9. Work location search functionality on job refusal page in BH where work location is more than 50
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    And Insert new record
    And Select any customer and click work location drop down
    Then Work location options will be displayed and select any option from drop down

  Scenario: 10. Work location search functionality on job refusal page in BH where work location is less than 50
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    And Insert new record
    And Select any customer and click work location drop down
    Then Work location options will be displayed and select any option from drop down

  Scenario: 11. Bill Code option availability for Non-Contractual customer on job refusal page
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    And Insert new record
    And Select customer as '3085719', work location and enter value in job title/bill code
    Then Job Title/Bill Code will appear in correct format and select any option from drop down

  Scenario: 12. Job Title option availability for Contractual customer on job refusal page
    When User creates a canadian employee
    And User searches created employee by name and open employee
    And Select 'Add Job Refusal' action in employee overview page
    And Insert new record
    And Select customer as '3085719', work location and enter value in job title/bill code
    Then Job Title/Bill Code options will be displayed and select any option from drop down
