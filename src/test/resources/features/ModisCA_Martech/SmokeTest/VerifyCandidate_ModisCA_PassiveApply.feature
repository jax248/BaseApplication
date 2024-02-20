Feature: Passive Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Modis CA

  Scenario Outline: <SNo>. Verify that candidate is created for the job apply using passive apply
    Given A 'admin' user of department 'modissystemadmin' is logged into Bullhorn
    When User searches for the web applied employee from 'Modis CA' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Computer      | PDF  |
     