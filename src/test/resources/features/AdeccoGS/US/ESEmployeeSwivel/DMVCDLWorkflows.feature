@DMVCDLFeature
Feature: DMV/CDL
  Description: The purpose of this feature is to test the License scenarios on BH

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  @SanityTest @SmokeTest
  Scenario: 1. Submit a DMV for Employee with validation of error messages for required fields
    When User creates an employee
    And Click on 'DMV' tab
    And Click 'Class' field and do not select any value
    Then Error message should appear as 'Class Type is required' on DMV page
    And Select 'any value' from 'Class'
    And Click 'License ID' field and do not select any value
    Then Error message should appear as 'License ID is required' on DMV page
    And Enter 'any value' in 'License ID'
    And Click 'Issue State' field and do not select any value
    Then Error message should appear as 'Issue State is required' on DMV page
    And Select 'any value' from 'Issue State'
    And Click 'Issue Date' field and do not select any value
    Then Error message should not appear on DMV page
    And Select 'todays date - 10' from 'Issue Date'
    And Click 'Expiration Date' field and do not select any value
    Then Error message should appear as 'Expiration Date is required (mm/dd/yyyy)' on DMV page
    And Select 'todays date - 15' from 'Expiration Date'
    Then Error message should appear as 'Issue Date Must be prior to Expiration Date' on DMV page
    And Select 'todays date - 5' from 'Expiration Date'
    And Click on Submit in DMV page
    Then DMV details are saved successfully

  @SanityTest @SmokeTest
  Scenario: 2. Submit a CDL for Employee with validation of error messages for required fields
    When User creates an employee
    And Click on 'DMV' tab
    And Navigate to CDL section
    And Click 'Class' field and do not select any value
    Then Error message should appear as 'Class Type is required' on DMV page
    And Select 'any value' from 'Class'
    And Click 'License ID' field and do not select any value
    Then Error message should appear as 'License Id is required' on DMV page
    And Enter 'any value' in 'License ID'
    And Click 'Issue State' field and do not select any value
    Then Error message should appear as 'Issue State is required' on DMV page
    And Select 'any value' from 'Issue State'
    And Click 'Issue Date' field and do not select any value
    Then Error message should not appear on DMV page
    And Select 'todays date - 10' from 'Issue Date'
    And Click 'Expiration Date' field and do not select any value
    Then Error message should appear as 'Expiration Date is required (mm/dd/yyyy)' on DMV page
    And Select 'todays date - 15' from 'Expiration Date'
    Then Error message should appear as 'Issue Date Must be prior to Expiration Date' on DMV page
    And Select 'todays date - 5' from 'Expiration Date'
    And Click 'Medical Card Expiry Date' field and do not select any value
    Then Error message should appear as 'Medical card expiration date is required (mm/dd/yyyy)' on DMV page
    And Select 'todays date \\+ 60' from 'Medical Card Expiry Date'
    And Click 'Citation Completed On Date' field and do not select any value
    Then Error message should not appear on DMV page
    And Select 'todays date - 3' from 'Citation Completed On Date'
    Then Next citation due date will autopopulate to 365 days after 'todays date - 3' on DMV page
    And Select 'todays date - 1' from 'Suspension Date'
    Then Error message should appear as 'Note is required when suspension date is entered or changed' on DMV page
    And Enter 'any value' in 'Notes'
    And Click on Submit in DMV page
    Then DMV details are saved successfully

  @SanityTest @SmokeTest
  Scenario: 3. Verification of DMV details on DMV tab
    When User creates an employee
    And Click on 'DMV' tab
    Then DMV tab opens and category defaults to 'DMV'
    And All the details related DMV gets displayed
    But No CDL details are displayed on this tab

  @SanityTest @SmokeTest
  Scenario: 4. Verification of CDL details on DMV tab
    When User creates an employee
    And Click on 'DMV' tab
    And Navigate to CDL section
    Then DMV tab opens and category defaults to 'CDL'
    And All the details related CDL gets displayed
    But No DMV details are displayed on this tab

  @SanityTest @SmokeTest
  Scenario: 5. Verification of DMV-CDL details for an employee
    When User open and employee already has license under both DMV and CDL categories with DMV expiry greater than CDL
    And Click on 'DMV' tab
    Then DMV Category defaults to the licence 'DMV' which has greater Expiry Date

  @SanityTest @SmokeTest
  Scenario: 6. Verify Advanced filter for DMV license
    Given An employee which already have DMV license
    When User open Employee list view
    And Click on Search field
    Then Advanced Filter pop-up opens
    And Add below filter options as per above DMV employee and search
      | Class | License Id | Issue State | Issue Date | Expiration Date | Notes |
    Then Employee should be present in Employee list view page

  @SanityTest @SmokeTest
  Scenario: 7. Verify Advanced filter for CDL license
    Given An employee which already have CDL license
    When User open Employee list view
    And Click on Search field
    Then Advanced Filter pop-up opens
    And Add below filter options as per above CDL employee and search
      | Class | License Id | Issue State | Issue Date | Expiration Date | Notes | Medical Card Expiry Date | Citation Completed on Date | Next Citation Date | Suspension Date |
    Then Employee should be present in Employee list view page
