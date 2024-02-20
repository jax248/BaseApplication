Feature: Order integration from BH to CM
  Description: The purpose of this feature is to test the Order Creation restrictions and the fields’ integration of a new Order once created from BH to CM

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Validate User is not allowed to create order of type <BH_Order_Type> for status other than <BH_Order_Status> for customer type <Customer_Type>
    When User tries to create 'CA' Order of type '<BH_Order_Type>' and status other than '<BH_Order_Status>' is created in BH through 'Fast Add' option on '<Customer_Type>' customer with status 'Active', having 'Active' contact, created in CM
    Then User should not be able to create Order and receives error message

    Examples: 
      | SNo | Customer_Type   | BH_Order_Status             | BH_Order_Type |
      |   1 | Non Contractual | Draft, Accepting Candidates | Temp          |
      |   2 | Non Contractual | Draft, Accepting Candidates | Perm (POTD)   |
      |   3 | Non Contractual | Draft                       | Pipeline      |
      |   4 | Contractual     | Draft, Accepting Candidates | Temp          |
      |   5 | Contractual     | Draft, Accepting Candidates | Perm (POTD)   |
      |   6 | Contractual     | Draft                       | Pipeline      |

  Scenario Outline: <SNo>) Validate User is not allowed to create order of type <BH_Order_Type> is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer '<Customer_Status>', having '<Contact_Status>' contact, created in CM
    When User tries to create 'CA' Order of type '<BH_Order_Type>' and status 'Draft' is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer with status '<Customer_Status>', having '<Contact_Status>' contact, created in CM
    Then User should not be able to create Order and receives error message

    Examples: 
      | SNo | Add_Order_Option | Customer_Type   | Customer_Status | Contact_Status | BH_Order_Type |
      |   1 | Fast Add         | Non Contractual | Active          | Inactive       | Temp          |
      |   2 | Fast Add         | Non Contractual | Active          | Inactive       | Perm (POTD)   |
      |   3 | Fast Add         | Non Contractual | Active          | Inactive       | Pipeline      |
      |   4 | Fast Add         | Non Contractual | Inactive        | Active         | Temp          |
      |   5 | Fast Add         | Non Contractual | Inactive        | Active         | Perm (POTD)   |
      |   6 | Fast Add         | Non Contractual | Inactive        | Active         | Pipeline      |
      |   7 | Fast Add         | Non Contractual | Do not Service  | Active         | Temp          |
      |   8 | Fast Add         | Non Contractual | Do not Service  | Active         | Perm (POTD)   |
      |   9 | Fast Add         | Non Contractual | Do not Service  | Active         | Pipeline      |
      |  10 | Fast Add         | Contractual     | Active          | Inactive       | Temp          |
      |  11 | Fast Add         | Contractual     | Active          | Inactive       | Perm (POTD)   |
      |  12 | Fast Add         | Contractual     | Active          | Inactive       | Pipeline      |
      |  13 | Fast Add         | Contractual     | Inactive        | Active         | Temp          |
      |  14 | Fast Add         | Contractual     | Inactive        | Active         | Perm (POTD)   |
      |  15 | Fast Add         | Contractual     | Inactive        | Active         | Pipeline      |
      |  16 | Fast Add         | Contractual     | Do not Service  | Active         | Temp          |
      |  17 | Fast Add         | Contractual     | Do not Service  | Active         | Perm (POTD)   |
      |  18 | Fast Add         | Contractual     | Do not Service  | Active         | Pipeline      |
      |  19 | Contact Overview | Non Contractual | Active          | Inactive       | Temp          |
      |  20 | Contact Overview | Non Contractual | Active          | Inactive       | Perm (POTD)   |
      |  21 | Contact Overview | Non Contractual | Active          | Inactive       | Pipeline      |
      |  22 | Contact Overview | Non Contractual | Inactive        | Active         | Temp          |
      |  23 | Contact Overview | Non Contractual | Inactive        | Active         | Perm (POTD)   |
      |  24 | Contact Overview | Non Contractual | Inactive        | Active         | Pipeline      |
      |  25 | Contact Overview | Non Contractual | Do not Service  | Active         | Temp          |
      |  26 | Contact Overview | Non Contractual | Do not Service  | Active         | Perm (POTD)   |
      |  27 | Contact Overview | Non Contractual | Do not Service  | Active         | Pipeline      |
      |  28 | Contact Overview | Contractual     | Active          | Inactive       | Temp          |
      |  29 | Contact Overview | Contractual     | Active          | Inactive       | Perm (POTD)   |
      |  30 | Contact Overview | Contractual     | Active          | Inactive       | Pipeline      |
      |  31 | Contact Overview | Contractual     | Inactive        | Active         | Temp          |
      |  32 | Contact Overview | Contractual     | Inactive        | Active         | Perm (POTD)   |
      |  33 | Contact Overview | Contractual     | Inactive        | Active         | Pipeline      |
      |  34 | Contact Overview | Contractual     | Do not Service  | Active         | Temp          |
      |  35 | Contact Overview | Contractual     | Do not Service  | Active         | Perm (POTD)   |
      |  36 | Contact Overview | Contractual     | Do not Service  | Active         | Pipeline      |
