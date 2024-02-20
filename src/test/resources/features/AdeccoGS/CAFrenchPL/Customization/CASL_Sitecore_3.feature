Feature: CASL requirements for Employee, Lead and Contact
  Description: The purpose of this feature is to validate CASL requirements for Employee, Contact and Lead in BH.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Employee CASL validation - BH Verify - <Web Apply Type>
    When User waits for '<Web Apply Type>' employee from Site 'AdeccoCA' to sync to BH
    Then User validates the following column values in List view Page
      | Entity Name                           | Employee                                |
      | Concentement d'envoi textos et emails | <Concentement d'envoi textos et emails> |
      | Retrait - Liste d'envoi massif        | <Retrait - Liste d'envoi massif>        |
      | Envoi de textos                       | <Envoi de textos>                       |
    And Following column values are not editable on the List view Page
      | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Web Apply Type | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
      |   1 | Active Apply   | Consentement implicite                | Non                            | Oui             |
      |   2 | Passive Apply  | Consentement implicite                | Non                            | Oui             |
      |   3 | Guest Apply    | Consentement implicite                | Non                            | Oui             |
