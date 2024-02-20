Feature: Shortlist and Calendar validation
  Description: The purpose of this feature is to validate Shortlist/Assignment/Calendar UI updates and Auto shortlist note creation in BH.

  Background: 
    Given A 'Standard' user is logged into Bullhorn

  Scenario: 1ai) Verify Auto notes creation for Shortlists in BH
    When User create 'CA' job/order so that it not Synch to CM
    And User creates an 'CA' employee without CM/additional details
    And User adds shortlist to Employee
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1aii) Verify Auto notes creation for Shortlists in BH
    When User create 'CA' job/order so that it not Synch to CM
    And User creates an 'CA' employee without CM/additional details
    And User adds shortlist to Employee
    And User updates Shorlist 'once' to update Status to 'Web Response Reviewed'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1aiii) Verify Auto notes creation for Shortlists in BH
    When User create 'CA' job/order so that it not Synch to CM
    And User creates an 'CA' employee without CM/additional details
    And User adds shortlist to Employee
    And User updates Shorlist 'more than once' to update Status to 'Web Response Reviewed,Matched'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1aiv) Verify Auto notes creation for Shortlists in BH
    When User create 'CA' job/order twice
    And User creates an 'CA' employee without CM/additional details
    And User adds shortlist to Employee twice
    Then User validates if notes are created when multiple shortlists are updated

  Scenario: 1av) Verify Auto notes creation for Shortlists in BH
    When User create 'CA' job/order so that it not Synch to CM
    And User creates an 'CA' employee without CM/additional details
    And User adds shortlist to Employee
    And User updates Shortlist for any other field except status
    Then User Validates if notes is 'not created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 2. Verify UI updates in Shortlists and Assignments in BH
    Then 'CA' User validates the Columns added with value - Primary Phone number and Shift Availability on the Shortlist ListView Page
    And User validates the Data for Primary Phone number and Shift Availability not to be displayed on the Shortlist Summary
    And User validates the Column added with value - SIN Last 4 on the Assignment ListView Page
    And User validates SIN Last 4 field is not disaplyed on the Assignment Overview Page

  Scenario Outline: <SNo>)Verify updates in Calendar – Add Appointment screen in BH
    When User create an Appointment through Calendar for an 'CA' Employee with '<Data>'
    Then Verifies the Employee status, Employee Type, Owning Office, Phone Number on Employee Overview/Edit page
    And Verifies appointment is created for a Employee in Activity tab under Related Appointments section

    Examples: 
      | SNo | Data                                                                  |
      | 3a  | Unique First name, Last Name, phone and email                         |
      | 3b  | Duplicate Email, Last Name and first two letters of first name        |
      | 3c  | Duplicate phone number, Last Name and first two letters of first name |

  Scenario: 4. Verify updates in Calendar – Add Appointment screen in BH
    Then User Validates that Add Apoointment option is not present in Add Button Menu
