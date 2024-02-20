Feature: Passive Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from SCI

  Scenario: 1. Verify that candidate is created for the job apply using passive apply on SCI
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn
     When User searches for the web applied employee from 'SCI' via source 'My Computer' and resume 'PDF'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file
