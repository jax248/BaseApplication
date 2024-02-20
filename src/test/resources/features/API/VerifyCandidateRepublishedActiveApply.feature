Feature: Active Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from API

  Scenario Outline: <SNo>. Verify that candidate is created for the job apply using Active apply
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn
    When User searches for the web applied employee from 'API' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Computer      | PDF  |
