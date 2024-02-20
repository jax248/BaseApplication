Feature: Active Web Applies from Adecco CA -Smoke
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from AdeccoCA

  Scenario: Candidate verification in BH for active apply from Adecco CA
    Given  A 'standard' user is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco Canada' via source 'Your Computer' and resume 'DOC'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file
