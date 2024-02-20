Feature: Active Web Applies from Adecco CA for an existing user in AdeccoCA
  Description: The purpose of this feature is to verify candidate synced to BH on Active Apply from AdeccoCA when active
  apply is done by an existing user

  Scenario Outline: <SNo>. Candidate verification in BH for active apply by existing user from Adecco CA using source '<Resume Source>' type: '<Type>'
   Given  A 'standard' user is logged into Bullhorn
    When User searches for the web applied employee from AdeccoCA via source '<Resume Source>' and resume '<Type>'
    Then Employee should be present in Employee list view page
    And Resume name should be same as mentioned in the file

    Examples: 
      | SNo | Resume Source | Type |
      |   1 | Manually      | NA   |
      |   2 | Your Computer | PDF  |
      |   3 | Dropbox       | PDF  |
      |   4 | Drive         | PDF  |
