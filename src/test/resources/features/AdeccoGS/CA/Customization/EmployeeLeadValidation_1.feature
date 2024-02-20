Feature: Employee & Lead Validation
  Description: The purpose of this feature is to validate various Employee Customization features in BH.

  Scenario Outline: 1-<SNo>) Employee's personal and general details validation
    When A 'Standard' user is logged into Bullhorn
    Then 'Standard' User validates '<PhoneNo>' phone, '<Email>' email, '<Address>' address for an Employee with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo            | Email   | Address | Country     | Action   |
      |   1 | invalid            | invalid | invalid | CA          | Added    |
      |   2 | invalid            | invalid | invalid | US          | Added    |
      |   3 | valid              | invalid | invalid | CA          | Added    |
      |   4 | valid              | invalid | invalid | US          | Added    |
      |   5 | valid              | valid   | invalid | CA          | Added    |
      |   6 | valid              | valid   | invalid | US          | Added    |
      |   7 | one plus 10 digits | valid   | valid   | CA          | Added    |
      |   8 | one plus 10 digits | valid   | valid   | US          | Added    |
      |   9 | valid              | valid   | valid   | Afghanistan | Added    |
      |  10 | invalid            | invalid | invalid | CA          | Edited   |
      |  11 | valid              | invalid | invalid | CA          | Edited   |
      |  12 | valid              | valid   | invalid | CA          | Edited   |
      |  13 | one plus 10 digits | valid   | valid   | CA          | Edited   |
      |  14 | valid              | valid   | valid   | Afghanistan | Edited   |
      |  15 | NA                 | NA      | NA      | CA          | ListView |
      |  16 | invalid            | invalid | invalid | US          | Edited   |
      |  17 | valid              | invalid | invalid | US          | Edited   |
      |  18 | valid              | valid   | invalid | US          | Edited   |
      |  19 | one plus 10 digits | valid   | valid   | US          | Edited   |
      |  20 | valid              | valid   | valid   | Afghanistan | Edited   |
      |  21 | NA                 | NA      | NA      | US          | ListView |

  Scenario Outline: 2-<SNo>) Employee's personal and general details validation
    When A 'Admin' user is logged into Bullhorn and switches to 'Adecco GS Canada QA'
    Then 'Admin' User validates '<PhoneNo>' phone, '<Email>' email, '<Address>' address for an Employee with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo            | Email   | Address | Country     | Action   |
      |  22 | invalid            | invalid | invalid | CA          | Added    |
      |  23 | invalid            | invalid | invalid | US          | Added    |
      |  24 | valid              | invalid | invalid | CA          | Added    |
      |  25 | valid              | invalid | invalid | US          | Added    |
      |  26 | valid              | valid   | invalid | CA          | Added    |
      |  27 | valid              | valid   | invalid | US          | Added    |
      |  28 | one plus 10 digits | valid   | valid   | CA          | Added    |
      |  29 | one plus 10 digits | valid   | valid   | US          | Added    |
      |  30 | valid              | valid   | valid   | Afghanistan | Added    |
      |  31 | invalid            | invalid | invalid | CA          | Edited   |
      |  32 | valid              | invalid | invalid | CA          | Edited   |
      |  33 | valid              | valid   | invalid | CA          | Edited   |
      |  34 | one plus 10 digits | valid   | valid   | CA          | Edited   |
      |  35 | valid              | valid   | valid   | Afghanistan | Edited   |
      |  36 | valid              | valid   | valid   | CA          | ListView |
      |  37 | invalid            | invalid | invalid | US          | Edited   |
      |  38 | valid              | invalid | invalid | US          | Edited   |
      |  39 | valid              | valid   | invalid | US          | Edited   |
      |  40 | one plus 10 digits | valid   | valid   | US          | Edited   |
      |  41 | valid              | valid   | valid   | Afghanistan | Edited   |
      |  42 | valid              | valid   | valid   | US          | ListView |

  Scenario Outline: 3-<SNo>) Employee's First Name, Last Name, Birthday and SSN validation
    When A 'Standard' user is logged into Bullhorn
    Then 'Standard' CA User validates '<Name>' name, '<SSN>' sin, '<Birthday>' birthday for an Employee with country '<Country>' and type '<Type>' '<Action>' in BH

    Examples: 
      | SNo | Name   | SSN                         | Birthday | Country | Action   | Type                    |
      |   1 | spaces | blank                       | blank    | CA      | Added    | T4 (Temporary Employee) |
      |   2 | spaces | blank                       | blank    | US      | Added    | T4 (Temporary Employee) |
      |   3 | valid  | less than 9 digits          | valid    | CA      | Added    | T4 (Temporary Employee) |
      |   4 | valid  | less than 9 digits          | valid    | US      | Added    | T4 (Temporary Employee) |
      |   5 | valid  | begins with 9               | valid    | CA      | Added    | T4 (Temporary Employee) |
      |   6 | valid  | begins with 9               | valid    | US      | Added    | T4 (Temporary Employee) |
      |   7 | valid  | SSN and confirm SSN differs | valid    | CA      | Added    | T4 (Temporary Employee) |
      |   8 | valid  | SSN and confirm SSN differs | valid    | US      | Added    | T4 (Temporary Employee) |
      |   9 | valid  | blank                       | blank    | CA      | Added    | T4 (Temporary Employee) |
      |  10 | valid  | valid                       | valid    | CA      | Added    | T4 (Temporary Employee) |
      |  26 | spaces | blank                       | blank    | CA      | Edited   | T4 (Temporary Employee) |
      |  27 | valid  | less than 9 digits          | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  28 | valid  | begins with 9               | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  29 | valid  | SSN and confirm SSN differs | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  30 | valid  | valid                       | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  40 | NA     | NA                          | NA       | CA      | ListView | T4 (Temporary Employee) |
      |  41 | valid  | less than 9 digits          | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  42 | valid  | begins with 9               | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  43 | valid  | SSN and confirm SSN differs | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  44 | valid  | valid                       | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  45 | NA     | NA                          | NA       | US      | ListView | T4 (Temporary Employee) |
      |  49 | valid  | blank                       | blank    | US      | Added    | T4 (Temporary Employee) |
      |  50 | valid  | valid                       | valid    | US      | Added    | T4 (Temporary Employee) |

  #Commenting out as per defect 18722
  #|  52 | valid  | valid                       | valid    | US      | Added    | Subcontractor           |
  #|  16 | valid  | less than 9 digits          | valid    | CA      | Added    | Subcontractor           |
  #|  17 | valid  | less than 9 digits          | valid    | US      | Added    | Subcontractor           |
  #|  18 | valid  | SSN and confirm SSN differs | valid    | US      | Added    | Subcontractor           |
  #|  19 | valid  | SSN and confirm SSN differs | valid    | CA      | Added    | Subcontractor           |
  #|  20 | valid  |                   999999999 | valid    | CA      | Added    | Subcontractor           |
  #|  34 | valid  | less than 9 digits          | valid    | CA      | Edited   | Subcontractor           |
  #|  35 | valid  | SSN and confirm SSN differs | valid    | CA      | Edited   | Subcontractor           |
  #|  36 | valid  |                   999999999 | valid    | CA      | Edited   | Subcontractor           |
  #|  46 | valid  | less than 9 digits          | valid    | US      | Edited   | Subcontractor           |
  #|  47 | valid  | SSN and confirm SSN differs | valid    | US      | Edited   | Subcontractor           |
  #|  48 | valid  |                   999999999 | valid    | US      | Edited   | Subcontractor           |
  #|  11 | valid  | less than 9 digits          | valid    | CA      | Added    | Independent Contractor  |
  #|  12 | valid  | less than 9 digits          | valid    | US      | Added    | Independent Contractor  |
  #|  13 | valid  | SSN and confirm SSN differs | valid    | US      | Added    | Independent Contractor  |
  #|  14 | valid  | SSN and confirm SSN differs | valid    | CA      | Added    | Independent Contractor  |
  #|  15 | valid  |                   999999999 | valid    | CA      | Added    | Independent Contractor  |
  #|  21 | valid  | less than 9 digits          | valid    | CA      | Added    | Bill only               |
  #|  22 | valid  | less than 9 digits          | valid    | US      | Added    | Bill only               |
  #|  23 | valid  | SSN and confirm SSN differs | valid    | US      | Added    | Bill only               |
  #|  24 | valid  | SSN and confirm SSN differs | valid    | CA      | Added    | Bill only               |
  #|  25 | valid  |                   999999999 | valid    | CA      | Added    | Bill only               |
  #|  31 | valid  | less than 9 digits          | valid    | CA      | Edited   | Independent Contractor  |
  #|  32 | valid  | SSN and confirm SSN differs | valid    | CA      | Edited   | Independent Contractor  |
  #|  33 | valid  |                   999999999 | valid    | CA      | Edited   | Independent Contractor  |
  #|  37 | valid  | less than 9 digits          | valid    | CA      | Edited   | Bill only               |
  #|  38 | valid  | SSN and confirm SSN differs | valid    | CA      | Edited   | Bill only               |
  #|  39 | valid  |                   999999999 | valid    | CA      | Edited   | Bill only               |
  #|  51 | valid  | valid                       | valid    | US      | Added    | Independent Contractor  |
  #|  53 | valid  |                   999999999 | valid    | US      | Added    | Bill only               |
  
  Scenario Outline: 4-<SNo>) Employee's First Name, Last Name, Birthday and SSN validation
    When A 'Admin' user is logged into Bullhorn and switches to 'Adecco GS Canada QA'
    Then 'Admin' CA User validates '<Name>' name, '<SSN>' sin, '<Birthday>' birthday for an Employee with country '<Country>' and type '<Type>' '<Action>' in BH

    Examples: 
      | SNo | Name  | SSN                         | Birthday | Country | Action   | Type                    |
      |  54 | valid | less than 9 digits          | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  55 | valid | begins with 9               | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  56 | valid | SSN and confirm SSN differs | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  57 | valid | valid                       | valid    | CA      | Edited   | T4 (Temporary Employee) |
      |  58 | valid | valid                       | valid    | CA      | ListView | T4 (Temporary Employee) |
      |  59 | valid | less than 9 digits          | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  60 | valid | begins with 9               | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  61 | valid | SSN and confirm SSN differs | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  62 | valid | valid                       | valid    | US      | Edited   | T4 (Temporary Employee) |
      |  63 | valid | valid                       | valid    | US      | ListView | T4 (Temporary Employee) |

  Scenario Outline: 5-<SNo>) Email and Phone number validation in Lead
    When A 'Standard' user is logged into Bullhorn
    Then User validates '<PhoneNo>' phone, '<Email>' email for a Lead with country 'CA' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo            | Email   | Action   |
      |   1 | invalid            | invalid | Added    |
      |   2 | valid              | invalid | Added    |
      |   3 | one plus 10 digits | valid   | Added    |
      |   4 | invalid            | invalid | Edited   |
      |   5 | valid              | invalid | Edited   |
      |   6 | one plus 10 digits | valid   | Edited   |
      |   7 | NA                 | NA      | ListView |
