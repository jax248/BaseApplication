Feature: Active Web Applies 
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from PnL

  Scenario: 1. Verify that candidate is created for the job apply using Active apply
    Given A 'standard' user with name 'heather.malcolm' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco Canada' via source 'Votre ordinateur' and resume 'PDF'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file