Feature: Pipeline orders, order type restriction and Distribute Orders
  Description: The purpose of this feature is to create, post, convert into other Order Type and Distribute Order

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Verify user should create, post, convert into other Order Type and Distribute Order - 1
    When User creates 'CA' Order of type '<BH_Order_Type>' in BH through '<Add_Order_Method>' option on '<Customer_Type>' 'Active' customer created in CM
    And User posts job/order to Site 'Adecco CA'

    Examples: 
      | SNo | Add_Order_Method | Customer_Type   | BH_Order_Type |
      |   1 | Fast Add         | Non Contractual | Temp          |
