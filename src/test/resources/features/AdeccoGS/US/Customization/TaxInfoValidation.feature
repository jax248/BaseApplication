Feature: Tax Info Validation
  Description: The purpose of this feature is to validate Tax Info validations in BH

  Background: AGS US user is logged into BH.
    Given A 'Standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Validation of Local Additional Withholding Amount field on Tax Info tab
    When User searches 'US' Employee with state '<State>'
    And User enters '<Value>' value in field '<Field>' on the Tax Info tab in the Employee Profile
    And Enters mandatory details and save employee tax record
    Then A popup alert is <PopupDisplayed> having error message as '<ErrorMessage>' in Employee Tax Info page
    And Employee record is <Saved>

    Examples: 
      | SNo | State       | Field                    | Value  | Saved     | PopupDisplayed | ErrorMessage                      |
      |   1 | Arizona     | Arizona % Gross Wage     | a1B2$% | not saved | displayed      | Please enter only a numeric value |
      |   2 | Arizona     | Arizona % Gross Wage     |    1.3 | saved     | not displayed  | NA                                |
      |   3 | Mississippi | Annual Exemption Amt     | a1B2$% | not saved | displayed      | Please enter only a numeric value |
      |   4 | Mississippi | Annual Exemption Amt     |     10 | saved     | not displayed  | NA                                |
      |   5 | California  | Additional Allowance     | a1B2$% | not saved | displayed      | Please enter only a numeric value |
      |   6 | California  | Additional Allowance     |      5 | saved     | not displayed  | NA                                |
      |   7 | Puerto Rico | Additional withholding % | a1B2$% | not saved | displayed      | Please enter only a numeric value |
      |   8 | Puerto Rico | Additional withholding % |    101 | saved     | not displayed  | NA                                |

  Scenario Outline: <SNo>) Validate Employee with US <OriginalState> does not show Local Additional Withholding Amount field.
    When User searches 'US' Employee with state '<OriginalState>'
    Then Local Additional Withholding Amount field is not displayed in the Tax Info tab in the Employee Profile
    And User updates Employee address with '<NewState>'
    Then '<Field>' field is displayed in the Tax Info tab in the Employee Profile

    Examples: 
      | SNo | OriginalState        | NewState    | Field                    |
      |   1 | Alabama              | Arizona     | Arizona % Gross Wage     |
      |   2 | Alaska               | Arizona     | Arizona % Gross Wage     |
      |   3 | Arkansas             | Mississippi | Annual Exemption Amt     |
      |   4 | Colorado             | Mississippi | Annual Exemption Amt     |
      |   5 | Connecticut          | California  | Additional Allowance     |
      |   6 | Delaware             | California  | Additional Allowance     |
      |   7 | District of Columbia | Puerto Rico | Additional withholding % |
      |   8 | Florida              | Puerto Rico | Additional withholding % |
      |   9 | Georgia              | Arizona     | Arizona % Gross Wage     |
      |  10 | Hawaii               | Arizona     | Arizona % Gross Wage     |
      |  11 | Idaho                | Mississippi | Annual Exemption Amt     |
      |  12 | Illinois             | Mississippi | Annual Exemption Amt     |
      |  13 | Indiana              | California  | Additional Allowance     |
      |  14 | Iowa                 | California  | Additional Allowance     |
      |  15 | Kansas               | Puerto Rico | Additional withholding % |
      |  16 | Kentucky             | Puerto Rico | Additional withholding % |
      |  17 | Louisiana            | Arizona     | Arizona % Gross Wage     |
      |  18 | Maine                | Arizona     | Arizona % Gross Wage     |
      |  19 | Maryland             | Mississippi | Annual Exemption Amt     |
      |  20 | Massachusetts        | Mississippi | Annual Exemption Amt     |
      |  21 | Michigan             | California  | Additional Allowance     |
      |  22 | Minnesota            | California  | Additional Allowance     |
      |  23 | Missouri             | Puerto Rico | Additional withholding % |
      |  24 | Montana              | Puerto Rico | Additional withholding % |
      |  25 | Nebraska             | Arizona     | Arizona % Gross Wage     |
      |  26 | Nevada               | Arizona     | Arizona % Gross Wage     |
      |  27 | New Hampshire        | Mississippi | Annual Exemption Amt     |
      |  28 | New Jersey           | Mississippi | Annual Exemption Amt     |
      |  29 | New Mexico           | California  | Additional Allowance     |
      |  30 | New York             | California  | Additional Allowance     |
      |  31 | North Carolina       | Puerto Rico | Additional withholding % |
      |  32 | North Dakota         | Puerto Rico | Additional withholding % |
      |  33 | Ohio                 | Arizona     | Arizona % Gross Wage     |
      |  34 | Oklahoma             | Arizona     | Arizona % Gross Wage     |
      |  35 | Oregon               | Mississippi | Annual Exemption Amt     |
      |  36 | Pennsylvania         | Mississippi | Annual Exemption Amt     |
      |  37 | Rhode Island         | California  | Additional Allowance     |
      |  38 | South Carolina       | California  | Additional Allowance     |
      |  39 | South Dakota         | Puerto Rico | Additional withholding % |
      |  40 | Tennessee            | Puerto Rico | Additional withholding % |
      |  41 | Texas                | Arizona     | Arizona % Gross Wage     |
      |  42 | Utah                 | Arizona     | Arizona % Gross Wage     |
      |  43 | Vermont              | Mississippi | Annual Exemption Amt     |
      |  44 | Virginia             | Mississippi | Annual Exemption Amt     |
      |  45 | Washington           | California  | Additional Allowance     |
      |  46 | West Virginia        | California  | Additional Allowance     |
      |  47 | Wisconsin            | Puerto Rico | Additional withholding % |
      |  48 | Wyoming              | Puerto Rico | Additional withholding % |

  Scenario Outline: <SNo>) Validate when Employee state is updated with another US State then the Local Additional Withholding Amount field will also get updated on the Tax Info tab
    When User searches 'US' Employee with state '<OldState>'
    Then '<OldField>' field is displayed in the Tax Info tab in the Employee Profile
    And User updates Employee address with '<NewState>'
    Then '<NewField>' field is displayed in the Tax Info tab in the Employee Profile

    Examples: 
      | SNo | OldState    | OldField                 | NewState    | NewField                 |
      |   1 | Arizona     | Arizona % Gross Wage     | Puerto Rico | Additional withholding % |
      |   2 | Mississippi | Annual Exemption Amt     | California  | Additional Allowance     |
      |   3 | California  | Additional Allowance     | Mississippi | Annual Exemption Amt     |
      |   4 | Puerto Rico | Additional withholding % | Arizona     | Arizona % Gross Wage     |
