Feature: Employee creation for Canada
  
  Description: Employee creation for Canadian state

  Background: Employee is created in BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <Sno>)Employee is created for Canada <State>
    When User creates 'CA' Employee with state '<State>'
    Then Employee should be created successfully and write details to file

    Examples: 
      | Sno | State                 |
      |   1 | Alberta               |
      |   2 | British Columbia      |
      |   3 | Manitoba              |
      |   4 | New Brunswick         |
      |   5 | Newfoundland (NL)     |
      |   6 | Northwest Territories |
      |   7 | Nova Scotia           |
      |   8 | Ontario               |
      |   9 | Prince Edward Island  |
      |  10 | Saskatchewan          |
      |  11 | Yukon                 |
      |  12 | Quebec                |
