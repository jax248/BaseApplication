Feature: Order Status Updates Rules - BH
  Description: The purpose of this feature is to check the allowed, not allowed status for an order of particular status and other rules

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Order status update restriction and copy validation for Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' and updates to '<Updated_Status>' in BH on '<Customer_Type>' customer created in CM
    When User create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' in BH on '<Customer_Type>' customer created in CM for updating status to 'None'
    And User posts job/order to Site 'Adecco CA'

    Examples: 
      | SNo | BH_Order_Type | Customer_Type   | BH_Order_Status |
      |   1 | Perm (POTD)   | Non_contractual | Placed          |
      |   2 | Perm (POTD)   | Non_contractual | Completed       |
      |   3 | Direct Hire   | Non_contractual | Placed          |
      |   4 | Direct Hire   | Contractual     | Placed          |
