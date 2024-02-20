Feature: SER036780 Update in Easy Pay options
    Description: The purpose of this feature is to test Paper Check option removed for US – Georgia and enabled for other states of US and CANADA

  Scenario Outline: 1-<Sno>) Validate Paper Check option for Canada <State> is enabled
    Given A 'standard' user is logged into Bullhorn
    When 'CA' Employee with state '<State>' exists
    Then Paper Check option should appear as 'enabled' on Easy Pay Page
    Then User should able to select 'Paper Check' and save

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

  Scenario Outline: 2-<Sno>) Verify User is able to update Primary Address and Payment Method of the Employees from CA <From_State>,<From_Payment_Option> to US <To_State>,Direct Deposit
    Given A 'standard' user is logged into Bullhorn
    When User creates 'CA' Employee with state '<From_State>'
    Then User should able to select '<From_Payment_Option>' and save
    And User logs out and logs in with 'super admin' user and switches to 'Adecco GS Canada QA'
    And User updates Employee address with '<To_State>'
    Then Paper Check option should appear as '<Status>' on Easy Pay Page
    And User should able to select 'Direct Deposit' and save

    Examples: 
      | Sno | From_State            | From_Payment_Option | To_State | Status   |
      |   1 | Alberta               | Paper Check         | Georgia  | Disabled |
      |   2 | British Columbia      | Paper Check         | Georgia  | Disabled |
      |   3 | Manitoba              | Paper Check         | Georgia  | Disabled |
      |   4 | New Brunswick         | Paper Check         | Texas    | Disabled |
      |   5 | Newfoundland (NL)     | Paper Check         | Texas    | Disabled |
      |   6 | Northwest Territories | Paper Check         | Texas    | Disabled |
      |   7 | Nova Scotia           | Paper Check         | Texas    | Disabled |
      |   8 | Ontario               | Paper Check         | Texas    | Disabled |
      |   9 | Prince Edward Island  | Paper Check         | Texas    | Disabled |
      |  10 | Saskatchewan          | Paper Check         | Arizona  | Disabled |
      |  11 | Yukon                 | Paper Check         | Arizona  | Disabled |
      |  12 | Quebec                | Paper Check         | Arizona  | Disabled |
      |  13 | Alberta               | Direct Deposit      | Georgia  | Disabled |
      |  14 | British Columbia      | Direct Deposit      | Georgia  | Disabled |
      |  15 | Manitoba              | Direct Deposit      | Georgia  | Disabled |
      |  16 | New Brunswick         | Direct Deposit      | Texas    | Disabled |
      |  17 | Newfoundland (NL)     | Direct Deposit      | Texas    | Disabled |
      |  18 | Saskatchewan          | Direct Deposit      | Arizona  | Disabled |
      |  19 | Yukon                 | Direct Deposit      | Arizona  | Disabled |
      |  20 | Quebec                | Direct Deposit      | Arizona  | Disabled |
      |  21 | Ontario               | Paper Check         | New York | Enabled  |
      |  22 | Alberta               | Paper Check         | New York | Enabled  |
      |  23 | British Columbia      | Paper Check         | New York | Enabled  |
