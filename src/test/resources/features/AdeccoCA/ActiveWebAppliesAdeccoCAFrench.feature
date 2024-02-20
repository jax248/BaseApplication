Feature: Active Web Applies from Adecco CA French
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from AdeccoCA French

  Scenario Outline: <SNo>. Candidate verification in BH for active apply from Adecco CA French using source '<Resume Source>' type '<Type>'
    Given  A 'standard' user is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco Canada' via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source    | Type |
      |   1 | Dropbox          | PDF  |
      |   2 | Dropbox          | DOCX |
      |   3 | Dropbox          | DOC  |
      |   4 | Dropbox          | RTF  |
      |   5 | Dropbox          | TXT  |
      |   6 | Drive            | PDF  |
      |   7 | Drive            | DOCX |
      |   8 | Drive            | DOC  |
      |   9 | Drive            | RTF  |
      |  10 | Drive            | TXT  |
      |  11 | Votre ordinateur | PDF  |
      |  12 | Votre ordinateur | DOCX |
      |  13 | Votre ordinateur | DOC  |
      |  14 | Votre ordinateur | RTF  |
      |  15 | Votre ordinateur | TXT  |
