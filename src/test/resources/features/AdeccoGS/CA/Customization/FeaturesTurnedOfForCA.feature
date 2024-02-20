Feature: Customization Features turned off for AGS CA
  Description: The purpose of this feature is to validate Address Spectrum and State Filling status validation is turned off for AGS CA in BH.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: 1-<SNo>) Verify Address spectrum validation for Employee in BH
    When User creates 'Employee' having country as 'CA'
    And Updates Employee status to '<Status>' and <Address Type> address country to '<Country>'
    Then Error mesasge is <ErrorDisplayed> as '<Error Message>'
    And Employee record is <Save>

    Examples: 
      | SNo | Status                | Address Type      | Country | ErrorDisplayed | Error Message                                               | Save  |
      |   1 | Unassigned No Contact | Primary & Mailing | US      | displayed      | Primary and Mailing Address you entered is either not valid | saved |
      |   2 | In Process            | Primary & Mailing | US      | displayed      | Primary and Mailing Address you entered is either not valid | saved |
      |   3 | Unassigned No Contact | Primary & Mailing | CA      | not displayed  | NA                                                          | saved |
      |   4 | In Process            | Primary & Mailing | CA      | not displayed  | NA                                                          | saved |

  Scenario: 2. Verify State Filing status validation is turned off for CA in BH
    When User creates 'Employee' having country as 'CA'
    And Updates Employee Primary address for 'CA'
    Then Error mesasge is not displayed as 'NA'
    And Employee record is saved
