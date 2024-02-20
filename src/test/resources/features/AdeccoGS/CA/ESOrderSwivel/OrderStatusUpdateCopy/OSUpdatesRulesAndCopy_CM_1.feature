Feature: Order Status Updates Rules - CM - 1
  Description: The purpose of this feature is to check the allowed, not allowed status for an order of particular status and other rules

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Order status update restriction and copy validation for Order of type 'Temp' and status 'Accepting Candidates' and updates to '<Updated_Status>' in BH on '<Customer_Type>' customer created in CM - 1
    When User create 'CA' Order of type 'Temp' and status 'Accepting Candidates' in BH on '<Customer_Type>' customer created in CM for updating status to '<Updated_Status>'
    And User creates an 'CA' employee with CM/additional details

    Examples: 
      | SNo | Customer_Type   | Updated_Status |
      |   1 | Non Contractual | Placed         |
      |   2 | Contractual     | Placed         |
      |   3 | Non Contractual | Completed      |
      |   4 | Contractual     | Completed      |
