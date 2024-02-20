Feature: General Validation
  Description: The purpose of this feature is to validate various General Customization features in BH.

  Scenario Outline: <SNo>)Assignment modification validation
    When A 'Standard' user is logged into Bullhorn
    Then User validates there is no Edit tab to click and update the Assignment for Employment Type '<EmploymentType>'

    Examples: 
      | SNo | EmploymentType |
      | 1a  | Temp           |
      | 1b  | Direct Hire    |
      | 1c  | Pipeline       |
      | 1d  | Perm (POTD)    |
