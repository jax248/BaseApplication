Feature: Order Status Updates Rules - CM - 2
  Description: The purpose of this feature is to check the allowed, not allowed status for an order of particular status and other rules

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Order status update restriction and copy validation for Order of type 'Temp' and status 'Accepting Candidates' and updates to '<Updated_Status>' in BH on '<Customer_Type>' customer created in CM - 2
    Then 'CA' Order of status 'Accepting Candidates' updated to '<Updated_Status>' and type to 'Temp' in BH on '<Customer_Type>' customer created in CM
    And User 'copy' Order of type 'Temp' and status '<Updated_Status>'
    Then User validates the fields which are 'copied' and 'NA' in Order

    Examples: 
      | SNo | Customer_Type   | Updated_Status |
      |   1 | Non Contractual | Placed         |
      |   2 | Contractual     | Placed         |
      |   3 | Non Contractual | Completed      |
      |   4 | Contractual     | Completed      |
