Feature: Passive Web Applies from Modis US
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Modis US

  Scenario Outline: '<SNo>' Candidate verification in BH for Passive apply from Modis US Martech using source '<Resume Source>' type '<Type>'
    Given A 'standard' user of department 'tgrim.mod' is logged into Bullhorn
    When User searches for the web applied employee from 'Modis US' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | My Computer   | PDF  |
      |   2 | My Computer   | DOCX |
      |   3 | My Computer   | DOC  |
      |   4 | Dropbox       | PDF  |
      |   5 | Dropbox       | DOCX |
      |   6 | Dropbox       | DOC  |
      |   7 | Google Drive  | PDF  |
      |   8 | Google Drive  | DOCX |
      |   9 | Google Drive  | DOC  |
