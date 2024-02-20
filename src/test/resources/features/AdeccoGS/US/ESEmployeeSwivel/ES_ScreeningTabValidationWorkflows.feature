Feature: Eliminate Swivel – Validation of Screening tab Workflows
  Description: The purpose of this feature is to test the functioning of screening 
  tab in BH

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Validate all required fields to be filled on updating screening status from Not initiated to Completed
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Completed' on Screening Page and saves the data
    Then Error message should appear as 'Please enter the completed date for completed background check.' in screening page
    And Enter value in Completed Date field and save data in screening page
    Then Error message should appear as 'Please enter the results for this background check.' in screening page

  Scenario: 2. Validate Cancellation Reasons for screening of Cancelled status
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Cancelled' on Screening Page
    Then Following options should be available when selecting Cancellation reason
      | Customer cancelled assignment | Employee cancelled assignment | Assignment filled with another employee | Not required due to assignment length | Customer approved waiver | Integrated screening- not submitted |

  Scenario: 3. Validate that screening gets saved after filling the required fields for screening of Cancelled status
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Cancelled' on Screening Page
    And Fills all the mandatory fields for Cancellation and saves the data
    Then Screenings details should be saved successfully

  Scenario: 4. Validate that screening gets saved after filling the required fields for screening of Pending status
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Pending' on Screening Page
    And Fills all the mandatory fields for Pending and saves the data
    Then Screenings details should be saved successfully

  Scenario: 5. Validate  Results for screening of Competed status
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Completed' on Screening Page
    Then Following options should be available when selecting  Results
      | Accepted | Not Accepted |

  Scenario: 6. Validate that screening gets saved after filling the required fields for screening of Completed status
    When User creates an employee having owning office as '020319'
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Completed' on Screening Page
    And Fills all the mandatory fields for Completed and saves the data
    Then Screenings details should be saved successfully

  Scenario: 7. Validate all required fields to be filled on updating screening status from Not initiated to Pending
    When User creates a canadian employee
    And Click on 'Screening' tab
    And User updates the status from 'Not Initiated' to 'Pending' on Screening Page and saves the data
    Then Error message should appear as 'Please enter the due date for this background check.' in screening page
    And Enter value in Due Date field and save data in screening page
    Then Error message should appear as 'Please select a customer name for this background check.' in screening page
    And Enter value in Customer Name field and save data in screening page
    Then Screenings details should be saved successfully

  Scenario: 8. Validate all required fields to be filled on updating screening status from ‘Not initiated’ to ‘Cancelled'
    When An user updates the existing employee having owning office as '020319' screening from 'Not Initiated' to 'Cancelled' on Screening Page and saves the data
    Then Error message should appear as 'Please enter the cancellation date for cancelled background check.' in screening page
    And Enter value in Cancellation Date field and save data in screening page
    Then Error message should appear as 'Please enter the cancellation reason for cancelled background check.' in screening page

  Scenario: 9. Validate different options displayed under ‘Results’ field on updating Status from ‘Not Initiated’ to ‘Completed’ for Drug test screening with Oral fluid Onsite division
    When An user updates the existing employee having owning office as '020319' Drug test screening with Oral fluid Onsite division '10 PANEL ORAL FLUID' from 'Not Initiated' to 'Completed' on Screening Page
    Then Following options should be available when selecting  Results
      | Accepted | Inconclusive |
