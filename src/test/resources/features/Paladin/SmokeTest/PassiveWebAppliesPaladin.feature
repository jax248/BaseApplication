Feature: Passive Web Applies from Paladin
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Paladin

  Scenario: Candidate verification in BH for passive apply from Paladin
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn
    When User searches for the web applied employee from 'Paladin' via source 'Computer' and resume 'DOC'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file
