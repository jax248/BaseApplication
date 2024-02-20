Feature: SER036780 Update in Easy Pay options
  Description: The purpose of this feature is to test Paper Check option removed for US – Georgia and enabled for other states of US and CANADA

  Scenario Outline: 1-<Sno>)Validate Paper Check option for US <State> is <Status>
    Given A 'standard' user is logged into Bullhorn
    When 'US' Employee with state '<State>' exists
    Then Paper Check option should appear as '<Status>' on Easy Pay Page
    Then User should able to select '<Payment_Option>' and save

    Examples: 
      | Sno | State                | Status   | Payment_Option |
      |   1 | Alabama              | disabled | Direct Deposit |
      |   2 | Alaska               | disabled | Direct Deposit |
      |   3 | Arizona              | disabled | Direct Deposit |
      |   4 | Arkansas             | disabled | Direct Deposit |
      |   5 | California           | disabled | Direct Deposit |
      |   6 | Colorado             | disabled | Direct Deposit |
      |   7 | Connecticut          | disabled | Direct Deposit |
      |   8 | Delaware             | disabled | Direct Deposit |
      |   9 | District of Columbia | disabled | Direct Deposit |
      |  10 | Florida              | disabled | Direct Deposit |
      |  11 | Georgia              | disabled | Direct Deposit |
      |  12 | Hawaii               | disabled | Direct Deposit |
      |  13 | Idaho                | disabled | Direct Deposit |
      |  14 | Illinois             | disabled | Direct Deposit |
      |  15 | Indiana              | disabled | Direct Deposit |
      |  16 | Iowa                 | disabled | Direct Deposit |
      |  17 | Kansas               | disabled | Direct Deposit |
      |  18 | Kentucky             | disabled | Direct Deposit |
      |  19 | Louisiana            | disabled | Direct Deposit |
      |  20 | Maine                | disabled | Direct Deposit |
      |  21 | Maryland             | disabled | Direct Deposit |
      |  22 | Massachusetts        | disabled | Direct Deposit |
      |  23 | Michigan             | disabled | Direct Deposit |
      |  24 | Minnesota            | disabled | Direct Deposit |
      |  25 | Mississippi          | disabled | Direct Deposit |
      |  26 | Missouri             | disabled | Direct Deposit |
      |  27 | Montana              | disabled | Direct Deposit |
      |  28 | Nebraska             | disabled | Direct Deposit |
      |  29 | Nevada               | disabled | Direct Deposit |
      |  30 | New Jersey           | disabled | Direct Deposit |
      |  31 | New Mexico           | disabled | Direct Deposit |
      |  32 | North Carolina       | disabled | Direct Deposit |
      |  33 | North Dakota         | disabled | Direct Deposit |
      |  34 | Ohio                 | disabled | Direct Deposit |
      |  35 | Oklahoma             | disabled | Direct Deposit |
      |  36 | Oregon               | disabled | Direct Deposit |
      |  37 | Pennsylvania         | disabled | Direct Deposit |
      |  38 | Rhode Island         | disabled | Direct Deposit |
      |  39 | South Carolina       | disabled | Direct Deposit |
      |  40 | South Dakota         | disabled | Direct Deposit |
      |  41 | Tennessee            | disabled | Direct Deposit |
      |  42 | Texas                | disabled | Direct Deposit |
      |  43 | Utah                 | disabled | Direct Deposit |
      |  44 | Vermont              | disabled | Direct Deposit |
      |  45 | Virginia             | disabled | Direct Deposit |
      |  46 | Washington           | disabled | Direct Deposit |
      |  47 | West Virginia        | disabled | Direct Deposit |
      |  48 | Wisconsin            | disabled | Direct Deposit |
      |  49 | Wyoming              | disabled | Direct Deposit |
      |  50 | New Hampshire        | enabled  | Paper Check    |
      |  51 | New York             | enabled  | Paper Check    |
      |  52 | Puerto Rico          | enabled  | Paper Check    |

  Scenario Outline: 2-<Sno>)Verify User is able to update Primary Address and Payment Method of the Employees from US <From_State>, <From_Payment_Option> to US <To_State>, <To_Payment_Option>
    Given A 'standard' user is logged into Bullhorn
    When User creates 'US' Employee with state '<From_State>'
    Then User should able to select '<From_Payment_Option>' and save
    And User updates Employee address with '<To_State>'
    Then Paper Check option should appear as '<Status>' on Easy Pay Page
    And User should able to select '<To_Payment_Option>' and save

    Examples: 
      | Sno | From_State           | From_Payment_Option | To_State      | Status   | To_Payment_Option |
      |   1 | Alabama              | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   2 | Alaska               | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   3 | Arizona              | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   4 | Arkansas             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   5 | California           | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   6 | Colorado             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |   7 | Connecticut          | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |   8 | Delaware             | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |   9 | District of Columbia | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  10 | Florida              | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  11 | Georgia              | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  12 | Hawaii               | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  13 | Idaho                | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  14 | Illinois             | Direct Deposit      | Puerto Rico   | Enabled  | Paper Check       |
      |  15 | Indiana              | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  16 | Iowa                 | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  17 | Kansas               | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  18 | Kentucky             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  19 | Louisiana            | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  20 | Maine                | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  21 | Maryland             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  22 | Massachusetts        | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  23 | Michigan             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  24 | Minnesota            | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  25 | Mississippi          | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  26 | Missouri             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  27 | Montana              | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  28 | Nebraska             | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  29 | Nevada               | Direct Deposit      | New York      | Enabled  | Paper Check       |
      |  30 | New Jersey           | Direct Deposit      | New Hampshire | Enabled  | Paper Check       |
      |  31 | New Mexico           | Direct Deposit      | New Hampshire | Enabled  | Paper Check       |
      |  32 | North Carolina       | Direct Deposit      | New Hampshire | Enabled  | Paper Check       |
      |  33 | North Dakota         | Direct Deposit      | New Hampshire | Enabled  | Paper Check       |
      |  34 | Ohio                 | Direct Deposit      | New Hampshire | Enabled  | Paper Check       |
      |  35 | New York             | Paper Check         | Georgia       | Disabled | Direct Deposit    |
      |  36 | New Hampshire        | Paper Check         | Georgia       | Disabled | Direct Deposit    |
      |  36 | New York             | Direct Deposit      | Georgia       | Disabled | Direct Deposit    |
      |  37 | New Hampshire        | Direct Deposit      | Georgia       | Disabled | Direct Deposit    |
      |  38 | Puerto Rico          | Paper Check         | Arizona       | Disabled | Direct Deposit    |
      |  39 | Puerto Rico          | Direct Deposit       | Arizona       | Disabled | Direct Deposit    |

  Scenario Outline: 3-<Sno>)Verify User is able to update Primary Address and Payment Method of the Employees from US <From_State>,Direct Deposit to CA <To_State>,Paper Check
    Given A 'standard' user is logged into Bullhorn
    When User creates 'US' Employee with state '<From_State>'
    Then User should able to select 'Direct Deposit' and save
    And User logs out and logs in with 'admin' user and switches to 'Adecco GS QA'
    And User updates Employee address with '<To_State>'
    Then Paper Check option should appear as 'enabled' on Easy Pay Page
    And User should able to select 'Paper Check' and save

    Examples: 
      | Sno | From_State     | To_State         |
      |   1 | Oklahoma       | Alberta          |
      |   2 | Oregon         | Alberta          |
      |   3 | Pennsylvania   | Alberta          |
      |   4 | Rhode Island   | Alberta          |
      |   5 | South Carolina | Alberta          |
      |   6 | South Dakota   | Alberta          |
      |   7 | Tennessee      | British Columbia |
      |   8 | Texas          | British Columbia |
      |   9 | Utah           | British Columbia |
      |  10 | Vermont        | British Columbia |
      |  11 | Virginia       | British Columbia |
      |  12 | Washington     | British Columbia |
      |  13 | West Virginia  | British Columbia |
      |  14 | Wisconsin      | British Columbia |
      |  15 | Wyoming        | British Columbia |
      |  16 | New York       | British Columbia |
      |  17 | New Hampshire  | British Columbia |
      |  18 | Puerto Rico    | British Columbia |

  @NA
  Scenario Outline: 4-<Sno>)Validating Onboarding Complete for the Employees of different states
    Given A 'standard' user is logged into Bullhorn
    When User prescreens existing 'US' employee of state '<State>'
    And Recruiter assigns form package of '<State>' to the prescreened Employee in HRWC

    Examples: 
      | Sno | State                |
      |   1 | Alabama              |
      |   2 | Alaska               |
      |   3 | Arizona              |
      |   4 | Arkansas             |
      |   5 | California           |
      |   6 | Colorado             |
      |   7 | Connecticut          |
      |   8 | Delaware             |
      |   9 | District of Columbia |
      |  10 | Florida              |
      |  11 | Georgia              |
      |  12 | Hawaii               |
      |  13 | Idaho                |
      |  14 | Illinois             |
      |  15 | Indiana              |
      |  16 | Iowa                 |
      |  17 | Kansas               |
      |  18 | Kentucky             |
      |  19 | Louisiana            |
      |  20 | Maine                |
      |  21 | Maryland             |
      |  22 | Massachusetts        |
      |  23 | Michigan             |
      |  24 | Minnesota            |
      |  25 | Mississippi          |
      |  26 | Missouri             |
      |  27 | Montana              |
      |  28 | Nebraska             |
      |  29 | Nevada               |
      |  30 | New Jersey           |
      |  31 | New Mexico           |
      |  32 | North Carolina       |
      |  33 | North Dakota         |
      |  34 | Ohio                 |
      |  35 | Oklahoma             |
      |  36 | Oregon               |
      |  37 | Pennsylvania         |
      |  38 | Rhode Island         |
      |  39 | South Carolina       |
      |  40 | South Dakota         |
      |  41 | Tennessee            |
      |  42 | Texas                |
      |  43 | Utah                 |
      |  44 | Vermont              |
      |  45 | Virginia             |
      |  46 | Washington           |
      |  47 | West Virginia        |
      |  48 | Wisconsin            |
      |  49 | Wyoming              |
      |  50 | New Hampshire        |
      |  51 | New York             |
