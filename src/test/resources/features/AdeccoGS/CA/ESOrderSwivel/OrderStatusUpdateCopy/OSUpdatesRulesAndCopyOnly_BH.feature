Feature: Order Status Updates Rules - BH
  Description: The purpose of this feature is to check the allowed, not allowed status for an order of particular status and other rules

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Order status update restriction and copy validation for Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' and updates to '<Updated_Status>' in BH on '<Customer_Type>' customer created in CM
    When User create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' in BH on '<Customer_Type>' customer created in CM for updating status to '<Updated_Status>'
    Then User should '<Allowed_OR_Not>' allowed to update the status to '<Updated_Status>' from '<BH_Order_Status>'
    And User '<Copy>' Order of type '<BH_Order_Type>' and status '<Updated_Status>'
    Then User validates the fields which are '<Copy>' and 'NA' in Order
    And User posts job/order to Site 'Adecco CA'

    Examples: 
      | SNo | BH_Order_Type | Customer_Type   | BH_Order_Status      | Allowed_OR_Not | Updated_Status       | Copy |
      |   1 | Temp          | Non_contractual | Draft                | allowed        | Accepting Candidates | Copy |
      |   2 | Temp          | Non_contractual | Draft                | allowed        | On Hold              | Copy |
      |   4 | Temp          | Non_contractual | Draft                | Not allowed    | Completed            | NA   |
      |   5 | Temp          | Non_contractual | Accepting Candidates | allowed        | On Hold              | NA   |
      |   6 | Temp          | Non_contractual | Accepting Candidates | Not allowed    | Placed               | NA   |
      |   7 | Temp          | Non_contractual | Accepting Candidates | Not allowed    | Draft                | NA   |
      |   8 | Temp          | Non_contractual | Accepting Candidates | Not allowed    | Completed            | NA   |
      |   9 | Temp          | Non_contractual | Declined             | allowed        | None                 | Copy |
      |  10 | Temp          | Non_contractual | Canceled             | allowed        | Draft                | NA   |
      |  11 | Temp          | Non_contractual | Canceled             | allowed        | Accepting Candidates | NA   |
      |  13 | Temp          | Non_contractual | Canceled             | Not allowed    | On Hold              | NA   |
      |  14 | Temp          | Non_contractual | Canceled             | Not allowed    | Declined             | NA   |
      |  15 | Temp          | Non_contractual | Canceled             | Not allowed    | Completed            | NA   |
      |  16 | Temp          | Non_contractual | On Hold              | Allowed        | Draft                | NA   |
      |  17 | Temp          | Non_contractual | On Hold              | Allowed        | Accepting Candidates | NA   |
      |  18 | Temp          | Non_contractual | On Hold              | Not allowed    | Placed               | NA   |
      |  19 | Temp          | Non_contractual | On Hold              | Not allowed    | Completed            | NA   |
      |  20 | Temp          | Non_contractual | On Hold              | Not allowed    | Declined             | NA   |
      |  21 | Temp          | Contractual     | Draft                | allowed        | Accepting Candidates | Copy |
      |  22 | Temp          | Contractual     | Draft                | allowed        | On Hold              | Copy |
      |  24 | Temp          | Contractual     | Draft                | Not allowed    | Completed            | NA   |
      |  25 | Temp          | Contractual     | Accepting Candidates | allowed        | On Hold              | NA   |
      |  26 | Temp          | Contractual     | Accepting Candidates | Not allowed    | Placed               | NA   |
      |  27 | Temp          | Contractual     | Accepting Candidates | Not allowed    | Draft                | NA   |
      |  28 | Temp          | Contractual     | Accepting Candidates | Not allowed    | Completed            | NA   |
      |  29 | Temp          | Contractual     | Declined             | allowed        | None                 | Copy |
      |  30 | Temp          | Contractual     | Canceled             | allowed        | Draft                | NA   |
      |  31 | Temp          | Contractual     | Canceled             | allowed        | Accepting Candidates | NA   |
      |  33 | Temp          | Contractual     | Canceled             | Not allowed    | On Hold              | NA   |
      |  34 | Temp          | Contractual     | Canceled             | Not allowed    | Declined             | NA   |
      |  35 | Temp          | Contractual     | Canceled             | Not allowed    | Completed            | NA   |
      |  36 | Temp          | Contractual     | On Hold              | Allowed        | Draft                | NA   |
      |  37 | Temp          | Contractual     | On Hold              | Allowed        | Accepting Candidates | NA   |
      |  38 | Temp          | Contractual     | On Hold              | Not allowed    | Placed               | NA   |
      |  39 | Temp          | Contractual     | On Hold              | Not allowed    | Completed            | NA   |
      |  40 | Temp          | Contractual     | On Hold              | Not allowed    | Declined             | NA   |
      |  41 | Perm (POTD)   | Non_contractual | Draft                | allowed        | Accepting Candidates | Copy |
      |  42 | Perm (POTD)   | Non_contractual | Draft                | allowed        | On Hold              | Copy |
      |  44 | Perm (POTD)   | Non_contractual | Draft                | Not allowed    | Completed            | NA   |
      |  45 | Perm (POTD)   | Non_contractual | Accepting Candidates | allowed        | On Hold              | NA   |
      |  46 | Perm (POTD)   | Non_contractual | Accepting Candidates | Not allowed    | Placed               | NA   |
      |  47 | Perm (POTD)   | Non_contractual | Accepting Candidates | Not allowed    | Draft                | NA   |
      |  48 | Perm (POTD)   | Non_contractual | Accepting Candidates | Not allowed    | Completed            | NA   |
      |  49 | Perm (POTD)   | Non_contractual | Declined             | allowed        | None                 | Copy |
      |  50 | Perm (POTD)   | Non_contractual | Canceled             | allowed        | Draft                | NA   |
      |  51 | Perm (POTD)   | Non_contractual | Canceled             | allowed        | Accepting Candidates | NA   |
      |  53 | Perm (POTD)   | Non_contractual | Canceled             | Not allowed    | On Hold              | NA   |
      |  54 | Perm (POTD)   | Non_contractual | Canceled             | Not allowed    | Declined             | NA   |
      |  55 | Perm (POTD)   | Non_contractual | Canceled             | Not allowed    | Completed            | NA   |
      |  56 | Perm (POTD)   | Non_contractual | On Hold              | Allowed        | Draft                | NA   |
      |  57 | Perm (POTD)   | Non_contractual | On Hold              | Allowed        | Accepting Candidates | NA   |
      |  58 | Perm (POTD)   | Non_contractual | On Hold              | Not allowed    | Placed               | NA   |
      |  59 | Perm (POTD)   | Non_contractual | On Hold              | Not allowed    | Completed            | NA   |
      |  60 | Perm (POTD)   | Non_contractual | On Hold              | Not allowed    | Declined             | NA   |
      |  61 | Perm (POTD)   | Contractual     | Draft                | allowed        | Accepting Candidates | Copy |
      |  62 | Perm (POTD)   | Contractual     | Draft                | allowed        | On Hold              | Copy |
      |  64 | Perm (POTD)   | Contractual     | Draft                | Not allowed    | Completed            | NA   |
      |  65 | Perm (POTD)   | Contractual     | Accepting Candidates | allowed        | On Hold              | NA   |
      |  66 | Perm (POTD)   | Contractual     | Accepting Candidates | Not allowed    | Placed               | NA   |
      |  68 | Perm (POTD)   | Contractual     | Accepting Candidates | Not allowed    | Completed            | NA   |
      |  69 | Perm (POTD)   | Contractual     | Placed               | allowed        | None                 | Copy |
      |  70 | Perm (POTD)   | Contractual     | Declined             | allowed        | None                 | Copy |
      |  71 | Perm (POTD)   | Contractual     | Canceled             | allowed        | Draft                | NA   |
      |  72 | Perm (POTD)   | Contractual     | Canceled             | allowed        | Accepting Candidates | NA   |
      |  74 | Perm (POTD)   | Contractual     | Canceled             | Not allowed    | On Hold              | NA   |
      |  75 | Perm (POTD)   | Contractual     | Canceled             | Not allowed    | Declined             | NA   |
      |  76 | Perm (POTD)   | Contractual     | Canceled             | Not allowed    | Completed            | NA   |
      |  77 | Perm (POTD)   | Contractual     | On Hold              | Allowed        | Draft                | NA   |
      |  78 | Perm (POTD)   | Contractual     | On Hold              | Allowed        | Accepting Candidates | Copy |
      |  79 | Perm (POTD)   | Contractual     | On Hold              | Not allowed    | Placed               | NA   |
      |  80 | Perm (POTD)   | Contractual     | On Hold              | Not allowed    | Completed            | NA   |
      |  81 | Perm (POTD)   | Contractual     | On Hold              | Not allowed    | Declined             | NA   |
      |  82 | Perm (POTD)   | Contractual     | Completed            | allowed        | None                 | Copy |
      |  83 | Direct Hire   | Non_contractual | Draft                | allowed        | Accepting Candidates | Copy |
      |  84 | Direct Hire   | Non_contractual | Draft                | allowed        | On Hold              | Copy |
      |  86 | Direct Hire   | Non_contractual | Draft                | Not allowed    | Completed            | NA   |
      |  87 | Direct Hire   | Non_contractual | Accepting Candidates | allowed        | On Hold              | NA   |
      |  88 | Direct Hire   | Non_contractual | Accepting Candidates | Not allowed    | Placed               | NA   |
      |  90 | Direct Hire   | Non_contractual | Accepting Candidates | Not allowed    | Completed            | NA   |
      |  91 | Direct Hire   | Non_contractual | Declined             | allowed        | None                 | Copy |
      |  92 | Direct Hire   | Non_contractual | Canceled             | allowed        | Draft                | NA   |
      |  93 | Direct Hire   | Non_contractual | Canceled             | allowed        | Accepting Candidates | NA   |
      |  95 | Direct Hire   | Non_contractual | Canceled             | Not allowed    | On Hold              | NA   |
      |  96 | Direct Hire   | Non_contractual | Canceled             | Not allowed    | Declined             | NA   |
      |  97 | Direct Hire   | Non_contractual | Canceled             | Not allowed    | Completed            | NA   |
      |  98 | Direct Hire   | Non_contractual | On Hold              | Allowed        | Draft                | NA   |
      |  99 | Direct Hire   | Non_contractual | On Hold              | Allowed        | Accepting Candidates | Copy |
      | 100 | Direct Hire   | Non_contractual | On Hold              | Not allowed    | Placed               | NA   |
      | 101 | Direct Hire   | Non_contractual | On Hold              | Not allowed    | Completed            | NA   |
      | 102 | Direct Hire   | Non_contractual | On Hold              | Not allowed    | Declined             | NA   |
      | 103 | Direct Hire   | Non_contractual | Completed            | Allowed        | None                 | Copy |
      | 104 | Direct Hire   | Contractual     | Draft                | allowed        | Accepting Candidates | Copy |
      | 105 | Direct Hire   | Contractual     | Draft                | allowed        | On Hold              | Copy |
      | 107 | Direct Hire   | Contractual     | Draft                | Not allowed    | Completed            | NA   |
      | 108 | Direct Hire   | Contractual     | Accepting Candidates | allowed        | On Hold              | NA   |
      | 109 | Direct Hire   | Contractual     | Accepting Candidates | Not allowed    | Placed               | NA   |
      | 111 | Direct Hire   | Contractual     | Accepting Candidates | Not allowed    | Completed            | NA   |
      | 112 | Direct Hire   | Contractual     | Declined             | allowed        | None                 | Copy |
      | 113 | Direct Hire   | Contractual     | Declined             | Not allowed    | All                  | NA   |
      | 114 | Direct Hire   | Contractual     | Canceled             | allowed        | Draft                | NA   |
      | 115 | Direct Hire   | Contractual     | Canceled             | allowed        | Accepting Candidates | NA   |
      | 117 | Direct Hire   | Contractual     | Canceled             | Not allowed    | On Hold              | NA   |
      | 118 | Direct Hire   | Contractual     | Canceled             | Not allowed    | Declined             | NA   |
      | 119 | Direct Hire   | Contractual     | Canceled             | Not allowed    | Completed            | NA   |
      | 120 | Direct Hire   | Contractual     | On Hold              | Allowed        | Draft                | NA   |
      | 121 | Direct Hire   | Contractual     | On Hold              | Allowed        | Accepting Candidates | NA   |
      | 122 | Direct Hire   | Contractual     | On Hold              | Not allowed    | Placed               | NA   |
      | 123 | Direct Hire   | Contractual     | On Hold              | Not allowed    | Completed            | NA   |
      | 124 | Direct Hire   | Contractual     | On Hold              | Not allowed    | Declined             | NA   |
      | 125 | Direct Hire   | Contractual     | Completed            | Allowed        | None                 | Copy |

  Scenario Outline: <SNo>) Order status update restriction and copy validation for Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' and updates to '<Updated_Status>' in BH on '<Customer_Type>' customer created in CM
    When User create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' in BH on '<Customer_Type>' customer created in CM for updating status to '<Updated_Status>'
    Then User should '<Allowed_OR_Not>' allowed to update the status to '<Updated_Status>' from '<BH_Order_Status>'
    And User '<Copy>' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>'
    Then User validates the fields which are '<Copy>' and 'NA' in Order
    And User posts job/order to Site 'Adecco CA'

    Examples: 
      | SNo | BH_Order_Type | Customer_Type   | BH_Order_Status      | Allowed_OR_Not | Updated_Status | Copy |
      |   3 | Temp          | Non_contractual | Draft                | Not allowed    | Placed         | Copy |
      |  12 | Temp          | Non_contractual | Canceled             | Not allowed    | Placed         | Copy |
      |  23 | Temp          | Contractual     | Draft                | Not allowed    | Placed         | Copy |
      |  32 | Temp          | Contractual     | Canceled             | Not allowed    | Placed         | Copy |
      |  43 | Perm (POTD)   | Non_contractual | Draft                | Not allowed    | Placed         | Copy |
      |  52 | Perm (POTD)   | Non_contractual | Canceled             | Not allowed    | Placed         | Copy |
      |  63 | Perm (POTD)   | Contractual     | Draft                | Not allowed    | Placed         | Copy |
      |  67 | Perm (POTD)   | Contractual     | Accepting Candidates | Not allowed    | Draft          | Copy |
      |  73 | Perm (POTD)   | Contractual     | Canceled             | Not allowed    | Placed         | Copy |
      |  85 | Direct Hire   | Non_contractual | Draft                | Not allowed    | Placed         | Copy |
      |  89 | Direct Hire   | Non_contractual | Accepting Candidates | Not allowed    | Draft          | Copy |
      |  94 | Direct Hire   | Non_contractual | Canceled             | Not allowed    | Placed         | Copy |
      | 106 | Direct Hire   | Contractual     | Draft                | Not allowed    | Placed         | Copy |
      | 110 | Direct Hire   | Contractual     | Accepting Candidates | Not allowed    | Draft          | Copy |
      | 116 | Direct Hire   | Contractual     | Canceled             | Not allowed    | Placed         | Copy |
      | 126 | Pipeline      | Non_contractual | Draft                | Not allowed    | None           | Copy |
      | 127 | Pipeline      | Contractual     | Draft                | Not allowed    | None           | Copy |
