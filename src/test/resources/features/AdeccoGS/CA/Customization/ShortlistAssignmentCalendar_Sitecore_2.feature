Feature: Shortlist and Calendar validation
  Description: The purpose of this eature is to validate Shortlist/Assignment/Calendar UI updates and Auto shortlist note creation in BH.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1b - i. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User create 'CA' job/order so that it not Synch to CM
    And User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1b - ii. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User create 'CA' job/order so that it not Synch to CM
    And User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shorlist 'once' to update Status to 'Web Response Reviewed'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1b - iii. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User create 'CA' job/order so that it not Synch to CM
    And User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shorlist 'more than once' to update Status to 'Web Response Reviewed,Matched'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 1b - iv. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User create 'CA' job/order twice
    And User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee twice
    Then User validates if notes are created when multiple shortlists are updated

  Scenario: 1b - v. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User create 'CA' job/order so that it not Synch to CM
    And User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shortlist for any other field except status
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs
