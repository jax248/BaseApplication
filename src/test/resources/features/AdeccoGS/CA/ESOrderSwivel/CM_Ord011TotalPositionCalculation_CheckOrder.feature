Feature: Eliminate Swivel – Order – Order Status Change Restrictions Workflows
  Description: The purpose of this feature is to test the Order status change restrictions.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 6.Validate Pending and Remaining counts will updated when Assignments are done on Order.
    When User opens job updated in CM and integrated to BH from file placed in folder 'CM_Ord011TotalPositionCalculation_Workflow_CA'
    And Click on 'Edit' tab in job order overview page
    Then Pending Field should have value '1'
    And # of Positions Remaining Field should have value '8'

  Scenario: 5.Validation message should appear when Total no. Positions is lowered as below the number of assignments already placed.
    When User opens job updated in CM and integrated to BH from file placed in folder 'CM_Ord011TotalPositionCalculation_Workflow_CA'
    And Click on 'Edit' tab in job order overview page
    And User updates the Total Positions to '1'
    And Click save button
    Then Error message should appear as 'You have not entered a note fr the requested change in Total Positions. Please enter a note for this change.' in Job Edit page
