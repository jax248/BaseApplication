Feature: Candidat Data Validation
  Description: The purpose of this feature is to validate various Candidat Customization features in BH.

  Scenario Outline: 1-<SNo>) Candidat's personal and general details validation - Standard User
    When A 'Standard' user is logged into Bullhorn
    Then 'Standard' User validates '<PhoneNo>' phone, '<Email>' email, '<Address>' address for an Employee with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo | Email   | Address | Country | Action   |
      |   1 | invalid | invalid | invalid | CA      | Added    |
      |   2 | valid   | valid   | valid   | CA      | Added    |
      |   3 | invalid | invalid | invalid | US      | Added    |
      |   4 | valid   | valid   | valid   | US      | Added    |
      |   5 | valid   | valid   | valid   | US      | Added    |
      |   6 | invalid | invalid | invalid | CA      | Edited   |
      |   7 | valid   | valid   | valid   | CA      | Edited   |
      |   8 | invalid | invalid | invalid | US      | Edited   |
      |   9 | valid   | valid   | valid   | US      | Edited   |
      |  10 | valid   | valid   | valid   | US      | Edited   |
      |  11 | NA      | NA      | NA      | CA      | ListView |
      |  12 | NA      | NA      | NA      | US      | ListView |

  Scenario Outline: 2-<SNo>) Candidat's personal and general details validation - Admin User
    When A 'Admin' user is logged into Bullhorn and switches to 'Adecco GS French Canada QA'
    Then 'Admin' User validates '<PhoneNo>' phone, '<Email>' email, '<Address>' address for an Employee with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo | Email   | Address | Country | Action   |
      |  13 | invalid | invalid | invalid | CA      | Edited   |
      |  14 | valid   | valid   | valid   | CA      | Edited   |
      |  15 | invalid | invalid | invalid | US      | Edited   |
      |  16 | valid   | valid   | valid   | US      | Edited   |
      |  17 | valid   | valid   | valid   | US      | Edited   |
      |  18 | invalid | invalid | invalid | CA      | ListView |
      |  19 | valid   | valid   | valid   | CA      | ListView |
      |  20 | invalid | invalid | invalid | US      | ListView |
      |  21 | valid   | valid   | valid   | US      | ListView |

  Scenario Outline: 3-<SNo>)Employee's First Name, Last Name, Birthday and SSN validation
    When A 'Standard' user is logged into Bullhorn
    Then 'Standard' CA User validates '<Name>' name, '<SSN>' sin, '<Birthday>' birthday for an Employee with country '<Country>' and type 'Temporaire' '<Action>' in BH

    Examples: 
      | SNo | Name   | SSN                         | Birthday | Country | Action |
      |   1 | spaces | blank                       | blank    | CA      | Added  |
      |   2 | spaces | blank                       | blank    | US      | Added  |
      |   3 | valid  | less than 9 digits          | valid    | CA      | Added  |
      |   4 | valid  | less than 9 digits          | valid    | US      | Added  |
      |   5 | valid  | begins with 9               | valid    | CA      | Added  |
      |   6 | valid  | begins with 9               | valid    | US      | Added  |
      |   7 | valid  | SSN and confirm SSN differs | valid    | CA      | Added  |
      |   8 | valid  | SSN and confirm SSN differs | valid    | US      | Added  |
      |   9 | valid  | blank                       | blank    | CA      | Added  |
      |  10 | valid  | valid                       | valid    | CA      | Added  |
      |  11 | spaces | blank                       | blank    | CA      | Edited |
      |  12 | spaces | blank                       | blank    | US      | Edited |
      |  13 | valid  | less than 9 digits          | valid    | CA      | Edited |
      |  14 | valid  | less than 9 digits          | valid    | US      | Edited |
      |  15 | valid  | begins with 9               | valid    | CA      | Edited |
      |  16 | valid  | begins with 9               | valid    | US      | Edited |
      |  17 | valid  | SSN and confirm SSN differs | valid    | CA      | Edited |
      |  18 | valid  | SSN and confirm SSN differs | valid    | US      | Edited |
      |  19 | valid  | blank                       | blank    | CA      | Edited |
      |  20 | valid  | valid                       | valid    | CA      | Edited |

  Scenario Outline: 4-<SNo>)Mobile phone number copy and Duplicate check validation
    When A 'Standard' user is logged into Bullhorn
    Then User validates '<Name>' Name, '<PrimaryPhone>' Primary Phone, '<MobilePhone>' Mobile Phone, '<Email>' Primary Email for an Employee with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | Name      | PrimaryPhone | MobilePhone | Email     | Country | Action                         |
      |   1 | Duplicate | NA           | BLANK       | NA        | CA      | Created Manually               |
      |   2 | NA        | NA           | BLANK       | Duplicate | CA      | Created Manually               |
      |   3 | Unique    |   9876543210 | BLANK       | NA        | CA      | Created Manually               |
      |   4 | NA        |   9876543210 | BLANK       | Unique    | CA      | Created Manually               |
      |   5 | NA        |   8956237410 | NA          | NA        | CA      | Updated Manually               |
      |   6 | NA        | NA           | BLANK       | NA        | CA      | Updated Manually               |
      |   7 | Duplicate | NA           | BLANK       | NA        | CA      | Created Through Resume Parsing |
      |   8 | NA        | NA           | BLANK       | Duplicate | CA      | Created Through Resume Parsing |
      |   9 | Unique    |   8976543210 | BLANK       | NA        | CA      | Created Through Resume Parsing |
      |  10 | NA        |   8976543210 | BLANK       | Unique    | CA      | Created Through Resume Parsing |
      |  11 | NA        |   8976543210 |  9876543210 | Unique    | CA      | Created Through Resume Parsing |
