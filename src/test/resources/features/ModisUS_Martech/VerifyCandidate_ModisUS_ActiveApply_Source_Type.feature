Feature: Passive Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Modis CA

  Scenario Outline: <SNo>. Verify that candidate is created for the job apply using passive apply
    Given A 'admin' user of department 'modissystemadmin' is logged into Bullhorn
    When User searches for the web applied employee from 'Modis US' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Dropbox       | PDF  |
      |   2 | Dropbox       | DOCX |
      |   3 | Dropbox       | DOC  |
      |   4 | Drive         | PDF  |
      |   5 | Drive         | DOCX |
      |   6 | Drive         | DOC  |
      |   7 | Computer      | PDF  |
      |   8 | Computer      | DOCX |
      |   9 | Computer      | DOC  |
