Feature: ORD011 - Total Positions calculations for US & CA
  Description: The purpose of this feature is to test Total Positions Calculations.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 5. Validation message should appear when Total no. Positions is lowered as below the number of assignments already placed.
    When User opens contact created in CM having customer with Work Locations from file placed in folder 'CM_Ord011TotalPositionCalculation_Workflow_CA'
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type 'Temp' and status 'Accepting Candidates' on the selected contact
