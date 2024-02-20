Feature: Eliminate Swivel – Validation of Screening/Background tab Workflows
  Description: The purpose of this feature is to test the functioning of background 
  tab in BH

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Verification of Screening tab on employee profile in BH
    When User open any employee
    Then Screenings tab should be displayed

  Scenario: 2. Insert screening on employee profile in BH
    When User open an any employee created in Custom match
    And Insert any new screening details
    Then Screenings details should be saved successfully

  Scenario: 3. Select specific screenings to be inserted on employee profile in BH
    When User open an any employee created in Custom match
    And Click on 'Screening' tab
    Then Following options to filter and sort screening should be available
      | Category | Item | Division | Longevity |

  Scenario: 4. Verification of different fields in Add screening details section on Screening results page in BH
    When User open an any employee created in Custom match
    And Click on 'Screening' tab
    Then Following fields should be available when inserting any new screening
      | Due Date | Completed Date | Cancellation Date | Cancellation Reason | Customer Name | Background Vendor | Comments | Status | Results | Email | Save | Cancel |

  Scenario: 5. Insert screenings on employee with validation of error messages for required fields
    When User open an any employee created in Custom match
    And Click on 'Screening' tab
    And Tries to save new screening without entering any data
    Then Error message should appear as 'Please enter the due date for this background check.' in screening page
    And Enter value in Due Date field and save data in screening page
    Then Error message should appear as 'Please select a vendor for this background check.' in screening page
    And Enter Non Integrated Vendor in Vendor field and save data in screening page
    Then Error message should appear as 'Please select a customer name for this background check.' in screening page
    And Enter value in Customer Name field and save data in screening page
    Then Screenings details should be saved successfully

  Scenario: 6. Display of screening details after inserting the screening record
    When User open an any employee created in Custom match
    And Insert any new screening details
    Then Screenings details should be saved successfully
    And User selects any screenign record from the list
    Then Screening details should be displayed with status as 'Not Initiated(\s+)(\d+)\/(\d+)\/(\d+) (\d+):(\d+) (AM|PM) (EDT|EST)', Background Check ID in the format '(\d+)' and advisory content as 'This background check is not associated with an assignment.'
