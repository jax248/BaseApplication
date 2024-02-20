Feature: Pipeline orders, order type restriction and Distribute Orders
  Description: The purpose of this feature is to create, post, convert into other Order Type and Distribute Order

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Verify user should create, post, convert into other Order Type and Distribute Order - 2
    Then Recruiter/Owner of Employee should be displayed correctly in BH
    But User is not allowed to update order type to '<Not_allowed_Order_Type>'
    And User is is able to update order type to '<Allowed_Order_Type>'
    Then User re-publish above posted order for Sitecote Site 'Adecco CA'

    Examples: 
      | SNo | Add_Order_Method | Customer_Type   | BH_Order_Type |
      |   1 | Fast Add         | Non Contractual | Temp          |
