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
      |   1 | Temp          | Draft                | Declined       | Optional           | other than    |
      |   2 | Temp          | Draft                | Canceled       | Optional           | other than    |
      |   3 | Perm (POTD)   | Draft                | Declined       | Optional           | other than    |
      |   4 | Perm (POTD)   | Draft                | Canceled       | Optional           | other than    |
      |   5 | Direct Hire   | Draft                | Declined       | Optional           | other than    |
      |   6 | Direct Hire   | Draft                | Canceled       | Optional           | other than    |
      |   7 | Temp          | Accepting Candidates | Declined       | Optional           | other than    |
      |   8 | Temp          | Accepting Candidates | Canceled       | Optional           | other than    |
      |   9 | Perm (POTD)   | Accepting Candidates | Declined       | Optional           | other than    |
      |  10 | Perm (POTD)   | Accepting Candidates | Canceled       | Optional           | other than    |
      |  11 | Direct Hire   | Accepting Candidates | Declined       | Optional           | other than    |
      |  12 | Direct Hire   | Accepting Candidates | Canceled       | Optional           | other than    |
      |  13 | Temp          | On Hold              | Canceled       | Optional           | other than    |
      |  14 | Perm (POTD)   | On Hold              | Canceled       | Optional           | other than    |
      |  15 | Direct Hire   | On Hold              | Canceled       | Optional           | other than    |
      |  16 | Temp          | Draft                | Declined       | Mandatory          | as            |
      |  17 | Temp          | Draft                | Canceled       | Mandatory          | as            |
      |  18 | Perm (POTD)   | Draft                | Declined       | Mandatory          | as            |
      |  19 | Perm (POTD)   | Draft                | Canceled       | Mandatory          | as            |
      |  20 | Direct Hire   | Draft                | Declined       | Mandatory          | as            |
      |  21 | Direct Hire   | Draft                | Canceled       | Mandatory          | as            |
      |  22 | Temp          | Accepting Candidates | Declined       | Mandatory          | as            |
      |  23 | Temp          | Accepting Candidates | Canceled       | Mandatory          | as            |
      |  24 | Perm (POTD)   | Accepting Candidates | Declined       | Mandatory          | as            |
      |  25 | Perm (POTD)   | Accepting Candidates | Canceled       | Mandatory          | as            |
      |  26 | Direct Hire   | Accepting Candidates | Declined       | Mandatory          | as            |
      |  27 | Direct Hire   | Accepting Candidates | Canceled       | Mandatory          | as            |
      |  28 | Temp          | On Hold              | Declined       | Mandatory          | as            |
      |  29 | Temp          | On Hold              | Canceled       | Mandatory          | as            |
      |  30 | Perm (POTD)   | On Hold              | Declined       | Mandatory          | as            |
      |  31 | Perm (POTD)   | On Hold              | Canceled       | Mandatory          | as            |
      |  32 | Direct Hire   | On Hold              | Declined       | Mandatory          | as            |
      |  33 | Direct Hire   | On Hold              | Canceled       | Mandatory          | as            |

  #Covering With assignment part - Error
  Scenario Outline: 2-<SNo>) Order Status Update to Declined or Canceled - With Assignment - Error
    When User create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' in BH on 'any' customer created in CM for updating status to '<Updated_Status>'
    And User creates an 'CA' employee without CM/additional details
    And User creates Placement on above created job/order and employee
    Then User not able to update 'CA' Job Order of status '<BH_Order_Status>' with assignment to status '<Updated_Status>', select reason closed other than 'Other -- See Comments' and enter value in Optional reason closed comments

    Examples: 
      | SNo | BH_Order_Type | BH_Order_Status      | Updated_Status |
      |  34 | Temp          | Accepting Candidates | Declined       |
      |  35 | Temp          | Accepting Candidates | Canceled       |
      |  36 | Perm (POTD)   | Accepting Candidates | Declined       |
      |  37 | Perm (POTD)   | Accepting Candidates | Canceled       |
      |  38 | Direct Hire   | Accepting Candidates | Declined       |
      |  39 | Direct Hire   | Accepting Candidates | Canceled       |
      |  40 | Temp          | On Hold              | Declined       |
      |  41 | Temp          | On Hold              | Canceled       |
      |  42 | Perm (POTD)   | On Hold              | Declined       |
      |  43 | Perm (POTD)   | On Hold              | Canceled       |
      |  44 | Direct Hire   | On Hold              | Declined       |
      |  45 | Direct Hire   | On Hold              | Canceled       |
