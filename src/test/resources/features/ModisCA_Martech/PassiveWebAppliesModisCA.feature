Feature: Active Web Applies from Modis CA
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Modis CA

  Scenario Outline: <SNo>. Candidate verification in BH for passive apply from Modis CA Martech using source '<Resume Source>' type '<Type>'
    Given A 'standard' user of department 'tgrim.mod' is logged into Bullhorn
    When User searches for the web applied employee from 'Modis CA' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Computer      | PDF  |
      |   2 | Computer      | DOCX |
      |   3 | Computer      | DOC  |
      |   4 | Dropbox       | PDF  |
      |   5 | Dropbox       | DOCX |
      |   6 | Dropbox       | DOC  |
      |   7 | Drive         | PDF  |
      |   8 | Drive         | DOCX |
      |   9 | Drive         | DOC  |
