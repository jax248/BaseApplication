Feature: Active Web Applies
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from SCI

  Scenario Outline: <SNo>.Verify that candidate is created for the job apply using Active apply on SCI via source '<Resume Source>' and resume '<Type>'
    Given A 'standard' user of department 'sheena.wright.sp' is logged into Bullhorn
    When User searches for the web applied employee from 'SCI' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file
  Examples: 
      | SNo | Resume Source | Type |
      |   1 | My Computer   | PDF  |
      |   2 | My Computer   | DOCX |
      |   3 | My Computer   | DOC  |
      |   4 | My Computer   | TXT  |
      |   5 | My Computer   | RTF  |
      |   6 | Google Drive  | PDF  |
      |   7 | Google Drive  | DOCX |
      |   8 | Google Drive  | DOC  |
      |   9 | Google Drive  | TXT  |
      |  10 | Google Drive  | RTF  |
      |  11 | Dropbox       | PDF  |
      |  12 | Dropbox       | DOCX |
      |  13 | Dropbox       | DOC  |
      |  14 | Dropbox       | TXT  |
      |  15 | Dropbox       | RTF  |
    