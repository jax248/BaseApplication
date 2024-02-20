Feature: Placement Validations
  Description: The purpose of this feature is to validate Placement requirements for Orders in BH.

  Scenario Outline: <SNo>)Placement creation and updates validation for different Order Types
    When A 'Standard' user is logged into Bullhorn
    Then User validates if hint indicating only Temp Assignments should be created in CM is '<Hint_Displayed>' when '<AssignMent_Type>' is '<Action>' for 'CA' Order of '<Type>' and '<Status>'

    Examples: 
      | SNo | Hint_Displayed | AssignMent_Type | Action | Type        | Status               |
      |   1 | displayed      | Assignment      | added  | Temp        | Draft                |
      |   2 | displayed      | Assignment      | added  | Temp        | Accepting Candidates |
      |   3 | displayed      | Assignment      | added  | Temp        | Placed               |
      |   4 | displayed      | Assignment      | added  | Temp        | Declined             |
      |   5 | displayed      | Assignment      | added  | Temp        | Canceled             |
      |   6 | displayed      | Assignment      | added  | Temp        | Completed            |
      |   7 | displayed      | Assignment      | added  | Temp        | On Hold              |
      |   8 | displayed      | Change Request  | added  | Temp        | Accepting Candidates |
      |   9 | displayed      | Change Request  | added  | Temp        | Placed               |
      |  10 | displayed      | Change Request  | added  | Temp        | Declined             |
      |  11 | displayed      | Change Request  | added  | Temp        | Canceled             |
      |  12 | displayed      | Change Request  | added  | Temp        | Completed            |
      |  13 | displayed      | Change Request  | added  | Temp        | On Hold              |
      |  14 | displayed      | Change Request  | added  | Temp        | Draft                |
      |  15 | displayed      | Change Request  | edited | Temp        | Accepting Candidates |
      |  16 | displayed      | Change Request  | edited | Temp        | Placed               |
      |  17 | displayed      | Change Request  | edited | Temp        | Declined             |
      |  18 | displayed      | Change Request  | edited | Temp        | Canceled             |
      |  19 | displayed      | Change Request  | edited | Temp        | Completed            |
      |  20 | displayed      | Change Request  | edited | Temp        | On Hold              |
      |  21 | displayed      | Change Request  | edited | Temp        | Draft                |
      |  22 | not displayed  | Assignment      | added  | Perm (POTD) | Draft                |
      |  23 | not displayed  | Assignment      | added  | Perm (POTD) | Accepting Candidates |
      |  24 | not displayed  | Assignment      | added  | Perm (POTD) | Placed               |
      |  25 | not displayed  | Assignment      | added  | Perm (POTD) | Declined             |
      |  26 | not displayed  | Assignment      | added  | Perm (POTD) | Canceled             |
      |  27 | not displayed  | Assignment      | added  | Perm (POTD) | Completed            |
      |  28 | not displayed  | Assignment      | added  | Perm (POTD) | On Hold              |
      |  29 | not displayed  | Change Request  | added  | Perm (POTD) | Accepting Candidates |
      |  30 | not displayed  | Change Request  | added  | Perm (POTD) | Placed               |
      |  31 | not displayed  | Change Request  | added  | Perm (POTD) | Declined             |
      |  32 | not displayed  | Change Request  | added  | Perm (POTD) | Canceled             |
      |  33 | not displayed  | Change Request  | added  | Perm (POTD) | Completed            |
      |  34 | not displayed  | Change Request  | added  | Perm (POTD) | On Hold              |
      |  35 | not displayed  | Change Request  | added  | Perm (POTD) | Draft                |
      |  36 | not displayed  | Change Request  | edited | Perm (POTD) | Accepting Candidates |
      |  37 | not displayed  | Change Request  | edited | Perm (POTD) | Placed               |
      |  38 | not displayed  | Change Request  | edited | Perm (POTD) | Declined             |
      |  39 | not displayed  | Change Request  | edited | Perm (POTD) | Canceled             |
      |  40 | not displayed  | Change Request  | edited | Perm (POTD) | Completed            |
      |  41 | not displayed  | Change Request  | edited | Perm (POTD) | On Hold              |
      |  42 | not displayed  | Change Request  | edited | Perm (POTD) | Draft                |
      |  43 | not displayed  | Assignment      | added  | Direct Hire | Draft                |
      |  44 | not displayed  | Assignment      | added  | Direct Hire | Accepting Candidates |
      |  45 | not displayed  | Assignment      | added  | Direct Hire | Placed               |
      |  46 | not displayed  | Assignment      | added  | Direct Hire | Declined             |
      |  47 | not displayed  | Assignment      | added  | Direct Hire | Canceled             |
      |  48 | not displayed  | Assignment      | added  | Direct Hire | Completed            |
      |  49 | not displayed  | Assignment      | added  | Direct Hire | On Hold              |
      |  50 | not displayed  | Change Request  | added  | Direct Hire | Accepting Candidates |
      |  51 | not displayed  | Change Request  | added  | Direct Hire | Placed               |
      |  52 | not displayed  | Change Request  | added  | Direct Hire | Declined             |
      |  53 | not displayed  | Change Request  | added  | Direct Hire | Canceled             |
      |  54 | not displayed  | Change Request  | added  | Direct Hire | Completed            |
      |  55 | not displayed  | Change Request  | added  | Direct Hire | On Hold              |
      |  56 | not displayed  | Change Request  | added  | Direct Hire | Draft                |
      |  57 | not displayed  | Change Request  | edited | Direct Hire | Accepting Candidates |
      |  58 | not displayed  | Change Request  | edited | Direct Hire | Placed               |
      |  59 | not displayed  | Change Request  | edited | Direct Hire | Declined             |
      |  60 | not displayed  | Change Request  | edited | Direct Hire | Canceled             |
      |  61 | not displayed  | Change Request  | edited | Direct Hire | Completed            |
      |  62 | not displayed  | Change Request  | edited | Direct Hire | On Hold              |
      |  63 | not displayed  | Change Request  | edited | Direct Hire | Draft                |
