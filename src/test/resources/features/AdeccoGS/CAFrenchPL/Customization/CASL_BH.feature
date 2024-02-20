Feature: CASL requirements for Employee, Lead and Contact
  Description: The purpose of this feature is to validate CASL requirements for Employee, Contact and Lead in BH in AGS CA French PL

  Background: 
    Given A 'Standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Create
    When User creates '<Entity>' having country as '<Country>'
    Then User validates the following column values in List view Page
      | Entity Name                           | <Entity>                                |
      | Concentement d'envoi textos et emails | <Concentement d'envoi textos et emails> |
      | Retrait - Liste d'envoi massif        | <Retrait - Liste d'envoi massif>        |
      | Envoi de textos                       | <Envoi de textos>                       |
    And Following column values are not editable on the List view Page
      | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity   | Country | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
      | 1a  | Candidat | CA FR   | Aucun consentement obtenu             | Oui                            | Non             |
      | 1b  | Candidat | US      | No Value Selected                     | Non                            | Oui             |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Create
    When User creates '<Entity>' having country as '<Country>'
    Then User validates the following column values in List view Page
      | Entity Name                                                  | <Entity>                                                       |
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | <Loi anti-pourriel (LCAP) – Consentement/Type de consentement> |
      | Opted Out                                                    | <Opted Out>                                                    |
      | Opted In - SMS Messages                                      | <Opted In - SMS Messages>                                      |
    And Following column values are not editable on the List view Page
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out | Opted In - SMS Messages |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity | Country | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out | Opted In - SMS Messages |
      | 1c  | Lead   | CA FR   | Pas de consentement                                          | Oui       | Non                     |
      | 1d  | Lead   | US      | No Value Selected                                            | Non       | Oui                     |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Create
    When User creates '<Entity>' having country as '<Country>'
    Then User validates the following column values in List view Page
      | Entity Name                                                  | <Entity>                                                       |
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | <Loi anti-pourriel (LCAP) – Consentement/Type de consentement> |
      | Opted Out - Mass Mailing                                     | <Opted Out - Mass Mailing>                                     |
      | Autorisation - Envoi de textos                               | <Autorisation - Envoi de textos>                               |
    And Following column values are not editable on the List view Page
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out - Mass Mailing | Autorisation - Envoi de textos |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity  | Country | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out - Mass Mailing | Autorisation - Envoi de textos |
      | 1e  | Contact | CA FR   | Pas de consentement                                          | Oui                      | Non                            |
      | 1f  | Contact | US      | No Value Selected                                            | Non                      | Oui                            |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Update
    When User creates '<Entity>' having country as 'CA FR'
    And User updates Consent Type of '<Entity>' to '<Loi anti-pourriel (LCAP) – Consentement/Type de consentement>'
    Then User validates the following column values in List view Page
      | Entity Name                                                  | <Entity>                                                       |
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | <Loi anti-pourriel (LCAP) – Consentement/Type de consentement> |
      | Opted Out                                                    | <Opted Out>                                                    |
      | Opted In - SMS Messages                                      | <Opted In - SMS Messages>                                      |
    And Following column values are not editable on the List view Page
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out | Opted In - SMS Messages |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out | Opted In - SMS Messages |
      | 1g  | Lead   | Pas de consentement                                          | Oui       | Non                     |
      | 1h  | Lead   | Désabonnement demandé                                        | Oui       | Non                     |
      | 1i  | Lead   | Sollicité – Carte daffaires                                  | Non       | Oui                     |
      | 1j  | Lead   | Sollicité – Consentement verbal                              | Non       | Oui                     |
      | 1k  | Lead   | Sollicité – Consentement écrit                               | Non       | Oui                     |
      | 1l  | Lead   | Sollicité – Consentement implicite                           | Non       | Oui                     |
      | 1m  | Lead   | Sollicité – Recommandation                                   | Non       | Oui                     |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Update
    When User creates '<Entity>' having country as 'CA FR'
    And User updates Consent Type of '<Entity>' to '<Loi anti-pourriel (LCAP) – Consentement/Type de consentement>'
    Then User validates the following column values in List view Page
      | Entity Name                                                  | <Entity>                                                       |
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | <Loi anti-pourriel (LCAP) – Consentement/Type de consentement> |
      | Opted Out - Mass Mailing                                     | <Opted Out - Mass Mailing>                                     |
      | Autorisation - Envoi de textos                               | <Autorisation - Envoi de textos>                               |
    And Following column values are not editable on the List view Page
      | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out - Mass Mailing | Autorisation - Envoi de textos |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity  | Loi anti-pourriel (LCAP) – Consentement/Type de consentement | Opted Out - Mass Mailing | Autorisation - Envoi de textos |
      | 1n  | Contact | Pas de consentement                                          | Oui                      | Non                            |
      | 1o  | Contact | Désabonnement demandé                                        | Oui                      | Non                            |
      | 1p  | Contact | Sollicité – Carte daffaires                                  | Non                      | Oui                            |
      | 1q  | Contact | Sollicité – Consentement verbal                              | Non                      | Oui                            |
      | 1r  | Contact | Sollicité – Consentement écrit                               | Non                      | Oui                            |
      | 1s  | Contact | Sollicité – Consentement implicite                           | Non                      | Oui                            |
      | 1t  | Contact | Sollicité – Recommandation                                   | Non                      | Oui                            |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH <Entity> Update
    When User creates '<Entity>' having country as 'CA FR'
    And User updates Consent Type of '<Entity>' to '<Concentement d'envoi textos et emails>'
    Then User validates the following column values in List view Page
      | Entity Name                           | <Entity>                                |
      | Concentement d'envoi textos et emails | <Concentement d'envoi textos et emails> |
      | Retrait - Liste d'envoi massif        | <Retrait - Liste d'envoi massif>        |
      | Envoi de textos                       | <Envoi de textos>                       |
    And Following column values are not editable on the List view Page
      | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity   | Concentement d'envoi textos et emails | Retrait - Liste d'envoi massif | Envoi de textos |
      | 1u  | Candidat | Aucun consentement obtenu             | Oui                            | Non             |
      | 1v  | Candidat | Consentement implicite                | Non                            | Oui             |
      | 1w  | Candidat | Désabonnement-email                   | Oui                            | Oui             |
      | 1x  | Candidat | Désabonnement-SMS                     | Non                            | Non             |
      | 1y  | Candidat | Désabonnement-email et SMS            | Oui                            | Non             |
      | 1z  | Candidat | Consentement reçu                     | Non                            | Oui             |
