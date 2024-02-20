Feature: Features turned off for AGS CA/Quebec
  Description: The purpose of this feature is to validate Address Spectrum and State Filling status validation is turned off for AGS CA/Quebec in BH

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: 1-<SNo>) Verify Address spectrum validation for Candidat in BH
    When User creates 'Employee' having country as 'CA FPL'
    And Updates Employee status to '<Status>' and <Address Type> address country to '<Country>'
    Then Error mesasge is <ErrorDisplayed> as '<Error Message>'
    And Employee record is <Save>

    Examples: 
      | SNo | Status     | Address Type      | Country | ErrorDisplayed | Error Message                                                                                    | Save  |
      |   1 | Disponible | Primary & Mailing | US      | displayed      | Primary and Mailing Address you entered is either not valid or does not have a matching tax code | saved |
      |   2 | En cours   | Primary & Mailing | US      | displayed      | Primary and Mailing Address you entered is either not valid or does not have a matching tax code | saved |
      |   3 | Disponible | Primary & Mailing | CA      | not displayed  | NA                                                                                               | saved |
      |   4 | En cours   | Primary & Mailing | CA      | not displayed  | NA                                                                                               | saved |

  Scenario: 2) Verify State Filing status validation is turned off for Quebec in BH
    When User creates 'Employee' having country as 'CA FPL'
    And Updates Employee Primary address for 'CA FPL'
    Then Error mesasge is not displayed as 'NA'
    And Employee record is saved
