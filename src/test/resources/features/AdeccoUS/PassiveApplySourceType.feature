Feature: Passive Apply for all type of resume.
  Description: Verify candidate synced to BH on Passive Apply from Adecco US

  Scenario Outline: <SNo> PA-All type upload resume candidate synced in BH
    Given A 'standard' user of department 'Lauren.Rotondo' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco US' via source '<Resume Source>' and resume '<Type>'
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
      |  10 | Manual        | NA   |
