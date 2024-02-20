Feature: Passive Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Modis CA

  Scenario: 1. Verify that candidate is created for the job apply using passive apply
    Given A 'admin' user of department 'modissystemadmin' is logged into Bullhorn
    When User searches for the web applied employee from 'Modis US' via source 'My Computer' and resume 'PDF'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    
