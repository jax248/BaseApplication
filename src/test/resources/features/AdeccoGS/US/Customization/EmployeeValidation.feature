Feature: Employee Validation
  Description: The purpose of this feature is to validate various Employee Customization features in BH.

  Scenario Outline: 1-<SNo>) Duplicate check validation while adding a new Employee
    When A 'Standard' user is logged into Bullhorn
    Then User validates '<Name>' Name, 'NA' Primary Phone, 'NA' Mobile Phone, '<Email>' Primary Email for an Employee with country 'US' '<Action>' in BH

    Examples: 
      | SNo | Name      | Email     | Action                         |
      |   1 | Duplicate | NA        | Created Manually               |
      |   2 | NA        | Duplicate | Created Manually               |
      |   3 | Unique    | NA        | Created Manually               |
      |   4 | NA        | Unique    | Created Manually               |
      |   5 | Duplicate | NA        | Created Through Resume Parsing |
      |   6 | NA        | Duplicate | Created Through Resume Parsing |
      |   7 | Unique    | NA        | Created Through Resume Parsing |
      |   8 | NA        | Unique    | Created Through Resume Parsing |

  #Marking it as NA as per defect 18722
  @NA
  Scenario Outline: 2-<SNo>) Subcontractor Employee's SSN validation
    When A '<User>' user is logged into Bullhorn
    Then '<User>' US User validates 'valid' name, '<SSN>' ssn, 'valid' birthday for an Employee with country '<Country>' and type 'Subcontractor' '<Action>' in BH

    Examples: 
      | SNo | SSN                         | Country | Action   | User     |
      |   1 | less than 9 digits          | CA      | Added    | Standard |
      |   2 | less than 9 digits          | US      | Added    | Standard |
      |   3 | SSN and confirm SSN differs | CA      | Added    | Standard |
      |   4 | SSN and confirm SSN differs | US      | Added    | Standard |
      |   5 |                   999999999 | US      | Added    | Standard |
      |   6 |                   999999999 | CA      | Added    | Standard |
      |   7 | less than 9 digits          | CA      | Edited   | Standard |
      |   8 | less than 9 digits          | US      | Edited   | Standard |
      |   9 | SSN and confirm SSN differs | CA      | Edited   | Standard |
      |  10 | SSN and confirm SSN differs | US      | Edited   | Standard |
      |  11 |                   999999999 | US      | Edited   | Standard |
      |  12 |                   999999999 | CA      | Edited   | Standard |
      |  21 | NA                          | US      | ListView | Standard |
      |  22 | NA                          | CA      | ListView | Standard |

  #Marking it as NA as per defect 18722
  @NA
  Scenario Outline: 2-<SNo>) Subcontractor Employee's SSN validation
    When A '<User>' user is logged into Bullhorn and switches to 'Adecco GS QA'
    Then '<User>' US User validates 'valid' name, '<SSN>' ssn, 'valid' birthday for an Employee with country '<Country>' and type 'Subcontractor' '<Action>' in BH

    Examples: 
      | SNo | SSN                         | Country | Action   | User  |
      |  13 | less than 9 digits          | CA      | Edited   | Admin |
      |  14 | less than 9 digits          | US      | Edited   | Admin |
      |  15 | SSN and confirm SSN differs | CA      | Edited   | Admin |
      |  16 | SSN and confirm SSN differs | US      | Edited   | Admin |
      |  17 |                   999999999 | US      | Edited   | Admin |
      |  18 |                   999999999 | CA      | Edited   | Admin |
      |  19 | NA                          | CA      | ListView | Admin |
      |  20 | NA                          | US      | ListView | Admin |
