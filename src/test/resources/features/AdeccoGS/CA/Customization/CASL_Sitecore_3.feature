Feature: CASL requirements for Employee, Lead and Contact
  Description: The purpose of this feature is to validate CASL requirements for Employee, Contact and Lead in BH.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Employee CASL validation - BH Verify
    When User waits for '<Web Apply Type>' employee from Site 'AdeccoCA' to sync to BH
    Then User validates the following column values in List view Page
      | Entity Name              | Employee                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS           | <Opted In - SMS>           |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Web Apply Type | Country | Consent Type      | Opted Out - Mass Mailing | Opted In - SMS |
      |   1 | Active Apply   | CA      | Implied Consent   | No                       | Yes            |
      |   2 | Passive Apply  | CA      | Implied Consent   | No                       | Yes            |
      |   3 | Passive Apply  | US      | No Value Selected | No                       | Yes            |
