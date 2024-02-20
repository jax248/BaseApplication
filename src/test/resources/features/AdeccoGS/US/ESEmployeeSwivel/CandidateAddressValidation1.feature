Feature: Candidate Address Validation - Existing
  Description: The purpose of this feature is to test the Candidate address validation on BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  @NA
  Scenario Outline: <SNo>. Verify Validation Message for valid Primary and invalid Mailing Address where employee status is <EmployeeStatus>
    When User openes employee of status '<EmployeeStatus>' with 'Valid' primary address and 'Invalid' mailing address
    And Click on 'Edit' tab
    Then Error message should appear 'Mailing Address has not been validated. Please enter a valid Address and click save.'
    And Mailing address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   1 | In Process     |
      |   3 | Available      |

  @NA
  Scenario Outline: <SNo>. Verify Validation Message for invalid Primary and valid Mailing Address where employee status is <EmployeeStatus>
    When User openes employee of status '<EmployeeStatus>' with 'Invalid' primary address and 'Valid' mailing address
    And Click on 'Edit' tab
    Then Error message should appear 'Primary Address has not been validated. Please enter a valid Address and click save.'
    And Primary address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   2 | In Process     |
      |   4 | Available      |

  @NA
  Scenario Outline: <SNo>. Verify validation message should appear where Employee status is <EmployeeStatus>, Invalid Primary address where address line 2 is mentioned except all fields and Valid Mailing address
    When User openes employee of status '<EmployeeStatus>' with 'Invalid' primary address and 'Valid' mailing address
    And Click on 'Edit' tab
    And In primary address, fill address line 2, state and country
    Then Error message should appear 'Primary Address has not been validated. Please enter a valid Address and click save.'
    And Primary address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   5 | In Process     |
      |   7 | Available      |

  @NA
  Scenario Outline: <SNo>. Verify validation message should appear where Employee status is <EmployeeStatus>, Invalid Mailing address where address line 2 is mentioned except all fields and Valid primary address
    When User openes employee of status '<EmployeeStatus>' with 'Valid' primary address and 'Invalid' mailing address
    And Click on 'Edit' tab
    And In mailing address, fill address line 2, state and country
    Then Error message should appear 'Mailing Address has not been validated. Please enter a valid Address and click save.'
    And Mailing address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   6 | In Process     |
      |   8 | Available      |

  Scenario: 9. Verify that employee status is New Lead when employee is manually created and entered primary or mailing address is of 'US'
    When User creates an employee
    Then In employee overview page, employee status should be 'New Lead'

  Scenario Outline: 11-<SNo>. Verify Validation Message for incorrectly updated Primary and Mailing Address for employee status in 'In Process' and 'Available'
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill invalid values in primary address and save
    Then Alert message should contain 'Primary Address you entered is either not valid'

    Examples: 
      | SNo | EmployeeStatus |
      |   3 | In Process     |
      |   5 | Available      |

  Scenario: 12. Verify OK button functionality after saving the record with incorrectly updated primary and mailing address
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', fill invalid values in primary address and save
    Then Alert message should contain 'If you are sure the address is correct'
    And Accept alert
    Then Employee record gets saved successfully

  Scenario: 13. Verify Cancel button functionality after saving the record with incorrectly updated primary and mailing address
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', fill invalid values in primary address and save
    Then Alert message should contain 'If you are sure the address is correct'
    And Decline alert
    Then Employee record not gets saved successfully

  @NA
  Scenario: 14. Verify Validation Message for incorrectly updated Primary and Mailing Address for employee status in 'Placed' and 'Placed Pending Start Expected'
    When User openes employee of status 'New Lead' with 'Valid' primary address, 'Valid' mailing address and country as 'United States'
    And Click on 'Edit' tab
    And Update status to 'Placed', fill invalid values in primary address and save
    Then Alert message should contain 'would like to save the record without validating'

  Scenario: 15. Verify that employee record gets saved on updating correct address after clicking on OK button
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', fill valid values in primary address and save
    Then Employee record gets saved successfully

  @NA
  Scenario: 16. Verify that employee record gets saved on updating correct address after clicking on OK button
    When User openes employee of status 'New Lead' with 'Valid' primary address, 'Valid' mailing address and country as 'United States'
    And Click on 'Edit' tab
    And Update status to 'In Process', fill invalid values in primary address and save
    Then Alert message should contain 'would like to save the record without validating'
    And Decline alert
    And Update status to 'Placed', fill valid values in primary address and save
    Then Employee record gets saved successfully
