Feature: Shortlist and Calendar validation AGS CA FPL - Sitecore
  Description: The purpose of this eature is to validate Shortlist/Assignment/Calendar UI updates and Auto shortlist note creation in BH.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario: 2i. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 2ii. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shorlist 'once' to update Status to 'Réponse web revue'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 2iii. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shorlist 'more than once' to update Status to 'Réponse web revue,Jumelé'
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs

  Scenario: 2iv. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee twice
    Then User validates if notes are created when multiple shortlists are updated

  Scenario: 2v. Verify Auto notes creation for Shortlists in BH for Web Response (Passive apply) Employees
    When User waits for 'Passive Apply' employee from Site 'AdeccoCA' to sync to BH
    And User adds shortlist to Employee
    And User updates Shortlist for any other field except status
    Then User Validates if notes is 'created' for Shortlist on the Linked Employee’s Overview and Notes Tabs
