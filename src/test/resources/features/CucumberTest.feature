Feature: Order Status Updates Rules - DC
  Description: The purpose of this feature is to check the allowed, not allowed status for an order of particular status and other rules

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  #Covering NA and Without assignment part - Saved
  Scenario Outline: 1-<SNo>) Order Status Update to Declined or Canceled - Without Assignment - No Error
    When User create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' in BH on 'any' customer created in CM for updating status to '<Updated_Status>'
    And User able to update 'CA' Job Order of status '<BH_Order_Status>' without assignment to status '<Updated_Status>', select reason closed <Reason_Closed> 'Other -- See Comments' and enter value in <Optional_Mandatory> reason closed comments
    Then Verify reason closed value in List view and Edit view pages

    Examples: 
      | SNo | BH_Order_Type | BH_Order_Status      | Updated_Status | Optional_Mandatory | Reason_Closed |
      |   7 | Temp          | Accepting Candidates | Declined       | Optional           | other than    |
