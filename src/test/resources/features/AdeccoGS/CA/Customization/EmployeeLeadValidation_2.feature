Feature: Employee & Lead Validation
  Description: The purpose of this feature is to validate various Employee Customization features in BH.

  Scenario Outline: 6-<SNo>)Mobile phone number copy and Duplicate check validation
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
