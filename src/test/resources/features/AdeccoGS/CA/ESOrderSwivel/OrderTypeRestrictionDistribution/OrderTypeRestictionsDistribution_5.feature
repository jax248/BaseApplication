Feature: Pipeline orders, order type restriction and Distribute Orders
  Description: The purpose of this feature is to create, post, convert into other Order Type and Distribute Order

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Verify user should create, post, convert into other Order Type and Distribute Order - 3
    And User distribute existing job/order to 'Amy Clemens'
    When A 'Standard' user is logged into Bullhorn
    And User posts job/order to Site 'Adecco CA'

    Examples: 
      | SNo | Add_Order_Method | Customer_Type   | BH_Order_Type |
      |   1 | Fast Add         | Non Contractual | Temp          |
