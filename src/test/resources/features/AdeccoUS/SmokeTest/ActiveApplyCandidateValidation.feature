Feature: Active Apply sync in BH
  Description: Verify candidate synced to BH on Active Apply from Adecco US

  Scenario: Active apply candidate sync in BH
    Given A 'standard' user of department 'Lauren.Rotondo' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco US' via source 'Computer' and resume 'DOC'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file