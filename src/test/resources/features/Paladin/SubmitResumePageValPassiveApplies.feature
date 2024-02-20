Feature: Passive Apply from Paladin
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Paladin. This feature file is used for Submit your resume validation scenario in Paladin

  Scenario: 1. Candidate verification in BH for passive apply from Paladin
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn
    When User searches for the web applied employee from file name 'Paladin_PassiveApplyComputerValidMOREThen1MB_doc.txt'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file
