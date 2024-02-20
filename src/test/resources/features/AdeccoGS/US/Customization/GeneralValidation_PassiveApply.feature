Feature: General Validation
  Description: The purpose of this feature is to validate various General Customization features in BH.

  Scenario: 1. Verify the cost center is correctly associated with the Employee’s ID and Owning Office when an Employee performs Passive Applies
    When A 'Standard' user is logged into Bullhorn
    Then User Validates Employee ID and Owning office of the employee based on 'Passive Apply' type from 'Adecco US' via source 'Computer' and resume 'DOC'