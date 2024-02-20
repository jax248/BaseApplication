Feature: Contact & Lead Validation AGS CA FPL
  Description: The purpose of this feature is to validate various Customization features implemented for Lead and a Contact in BH.

  Background: 
    Given A 'Standard' user is logged into Bullhorn

  Scenario Outline: 1-<SNo>) Email and Phone number validation in Lead
    Then User validates '<PhoneNo>' phone, '<Email>' email for a Lead with country 'CA' '<Action>' in BH

    Examples: 
      | SNo | PhoneNo            | Email   | Action   |
      |   1 | invalid            | invalid | Added    |
      |   2 | valid              | invalid | Added    |
      |   3 | one plus 10 digits | valid   | Added    |
      |   4 | invalid            | invalid | Edited   |
      |   5 | valid              | invalid | Edited   |
      |   6 | one plus 10 digits | valid   | Edited   |
      |   7 | NA                 | NA      | ListView |

  Scenario Outline: 2-<SNo>) Email and Phone number validation in Contact
    Then User validates '<PhoneNo>' phone, '<Email>' email for a Contact with country '<Country>' '<Action>' in BH

    Examples: 
      | SNo | Country | PhoneNo            | Email   | Action   |
      |   1 | CA      | invalid            | invalid | Added    |
      |   2 | CA      | valid              | invalid | Added    |
      |   3 | CA      | one plus 10 digits | valid   | Added    |
      |   4 | US      | invalid            | invalid | Added    |
      |   5 | US      | valid              | invalid | Added    |
      |   6 | US      | one plus 10 digits | valid   | Added    |
      |   7 | CA      | invalid            | invalid | Edited   |
      |   8 | CA      | valid              | invalid | Edited   |
      |   9 | CA      | one plus 10 digits | valid   | Edited   |
      |  10 | US      | invalid            | invalid | Edited   |
      |  11 | US      | valid              | invalid | Edited   |
      |  12 | US      | one plus 10 digits | valid   | Edited   |
      |  13 | India   | invalid            | invalid | Added    |
      |  14 | India   | valid              | invalid | Added    |
      |  15 | India   | one plus 10 digits | valid   | Added    |
      |  16 | India   | invalid            | invalid | Edited   |
      |  17 | India   | valid              | invalid | Edited   |
      |  18 | India   | one plus 10 digits | valid   | Edited   |
      |  19 | CA      | invalid            | invalid | ListView |
      |  20 | CA      | valid              | invalid | ListView |
      |  21 | CA      | one plus 10 digits | valid   | ListView |
      |  22 | US      | invalid            | invalid | ListView |
      |  23 | US      | valid              | invalid | ListView |
      |  24 | US      | one plus 10 digits | valid   | ListView |
      |  25 | India   | invalid            | invalid | ListView |
      |  26 | India   | valid              | invalid | ListView |
      |  27 | India   | one plus 10 digits | valid   | ListView |

  Scenario Outline: 3-<SNo>)Email and Phone number validation in Lead
    Then User validates phone format <PhoneFormat> for a Lead whose country updated to '<NewCountry>' from '<OldCountry>'

    Examples: 
      | SNo | OldCountry | NewCountry | PhoneFormat              |
      |   1 | US         | India      | Remains Same             |
      |   2 | CA         | India      | Remains Same             |
      |   3 | India      | US         | Change to (XXX) XXX-XXXX |
      |   4 | India      | CA         | Change to (XXX) XXX-XXXX |
