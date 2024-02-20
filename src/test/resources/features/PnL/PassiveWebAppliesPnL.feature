Feature: Passive Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from PnL

  Scenario Outline: <SNo> Verify that candidate is created for the job apply using passive apply on PnL using source '<Resume Source>' type '<Type>'
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn
    When User searches for the web applied employee from 'PnL' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Computer      | PDF  |
      |   2 | Computer      | DOCX |
      |   3 | Computer      | DOC  |
      |   4 | Computer      | TXT  |
      |   5 | Computer      | RTF  |
      |   6 | Dropbox       | PDF  |
      |   7 | Dropbox       | DOCX |
      |   8 | Dropbox       | DOC  |
      |   9 | Dropbox       | TXT  |
      |  10 | Dropbox       | RTF  |
      |  11 | Drive         | PDF  |
      |  12 | Drive         | DOCX |
      |  13 | Drive         | DOC  |
      |  14 | Drive         | TXT  |
      |  15 | Drive         | RTF  |
