Feature: Passive Web Applies from Paladin
  Description: The purpose of this feature is to verify candidate synced to BH on Passive Apply from Paladin

  Scenario Outline: <SNo>. Candidate verification in BH for passive apply from Paladin using source '<Resume Source>' doc type '<Type>'
    Given A 'standard' user of department 'tracy.roberts.sp' is logged into Bullhorn
    When User searches for the web applied employee from 'Paladin' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Dropbox       | PDF  |
      |   2 | Dropbox       | DOCX |
      |   3 | Dropbox       | DOC  |
      |   4 | Dropbox       | RTF  |
      |   5 | Dropbox       | TXT  |
      |   6 | Drive         | PDF  |
      |   7 | Drive         | DOCX |
      |   8 | Drive         | DOC  |
      |   9 | Drive         | RTF  |
      |  10 | Drive         | TXT  |
      |  11 | Computer      | PDF  |
      |  12 | Computer      | DOCX |
      |  13 | Computer      | DOC  |
      |  14 | Computer      | RTF  |
      |  15 | Computer      | TXT  |
