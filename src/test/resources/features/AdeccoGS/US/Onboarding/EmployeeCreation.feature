Feature: Employee creation for US
  
  Description: Employee creation for US state

  Background: Employee is created in BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <Sno>)Employee is created for US <State>
    When User creates 'US' Employee with state '<State>'
    Then Employee should be created successfully and write details to file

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
      |  52 | Puerto Rico          |
