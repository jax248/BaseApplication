Feature: Scoring Companies Validations
  Description: The purpose of this feature is to validate Ciblage d’entreprise and Mesure de relation tabs in a Customer profile along with the caluculation of the Pointage based on the data provided in these field.

  Background: 
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1-a) Verify fields and their configuration in the new tabs on the Companie profile.
    When User searches and open entity based on following filters
      | Client | NA | NA | NA |
    And Click and open 'Ciblage d'entreprise' tab of client
    And Click and open Add Ciblage d'entreprise client page
    And Validate following fields in Add Ciblage d'entreprise page
      | Nombre d'employés             | 0 = 1001 et +, 1 = 0 à 50 emp., 2 = 50 à 1000                                   |
      | Utilisation d'un competitéurs | 0 = Aucun, 1 = Plusieur compétiteurs, 2 = Utilise 1 compétiteur                 |
      | Entreprise déjà facturée      | 0 = Non, 1 = 24 mois, 2 = Dans les derniers 24 mois                             |
      | Besoins exprimés              | 0 = Aucun, 1 = Oui pas dans nos enjeux de dév, 2 = Oui et c'est dans nos enjeux |
      | Potentiel                     | 0 = 0 - 15 000 $, 1 = 15 000 $ - 25 000 $, 2 = 25 000 et +                      |
      | Pointage                      | 0                                                                           |
      | Période                       | BLANK                                                                           |
      | Conseiller                    | BLANK                                                                           |

  Scenario: 1-b) Verify fields and their configuration in the new tabs on the Companie profile.
    When User searches and open entity based on following filters
      | Client | NA | NA | NA |
    And Click and open 'QC Mesure' tab of client
    And Click and open Add Mesure de relation client page
    And Validate following fields in Add Mesure de relation client
      | Exclusivité Adecco                      | 0 = Utilise tjrs plusieurs compétiteurs, 1 = Utilise quelques fois des compétiteurs, 2 = Adecco est partenaire unique          |
      | Services utilisés                       | 0 = 1 service utilisé, 1= 2 services utilisés, 2 = 3 services et plus                                                          |
      | Nous informe de ses enjeux RH           | 0 = Jamais, 1 = À la demande, 2 = Client pro-actif                                                                             |
      | Nous réfère des clients                 | 0 = Jamais, 1 = 1 client, 2 = 2 clients et plus                                                                                |
      | Retour des communications/disponibilité | 0 = Ne retourne pas les appels, 1 = Retourne les appels / assez disponible, 2 = Retour des appels rapidement / très disponible |
      | Niveau d'interlocuteurs                 | 0 = ADM, 1 = Intermédaire, 2 = Décisionnel                                                                                     |
      | Nombre de contacts                      | 0 = Un, 1 = Deux, 2 = Trois et +                                                                                               |
      | Chiffre d'affaire                       | 0 = Décroissance, 1 = Stable, 2 = Croissance                                                                                   |
      | Pointage                                | 0                                                                                                                          |
      | Période                                 | BLANK                                                                                                                          |
      | Conseiller                              | BLANK                                                                                                                          |

  Scenario Outline: 2a-<SNo>) Verify the calculation of the Pointage value based on the data selected and saved on the new tabs - Add
    When User searches and open entity based on following filters
      | Client | NA | NA | NA |
    And Click and open '<ClientTab>' tab of client
    And Click and open Add <Screen> client page
    And Select '<DropDownValues>' in all drop downs and valid data in Période and Conseiller fields of <Screen> client page
    Then Verify that the Pointage field data also gets updated to '<PointageValue>' on <Screen> client page
    And Saves <Screen> client record
    Then All data diaplayes correctly in last row of <ClientTab> tab of client

    Examples: 
      | SNo | ClientTab            | Screen               | DropDownValues | PointageValue |
      |   1 | Ciblage d'entreprise | Ciblage d'entreprise | No             |             6 |
      |   2 | Ciblage d'entreprise | Ciblage d'entreprise |              0 |             0 |
      |   3 | Ciblage d'entreprise | Ciblage d'entreprise |              1 |             5 |
      |   4 | Ciblage d'entreprise | Ciblage d'entreprise |              2 |            10 |
      |   5 | QC Mesure            | Mesure de relation   | No             |             0 |
      |   6 | QC Mesure            | Mesure de relation   |              0 |             0 |
      |   7 | QC Mesure            | Mesure de relation   |              1 |             8 |
      |   8 | QC Mesure            | Mesure de relation   |              2 |            16 |

  Scenario Outline: 2b-<SNo>) Verify the calculation of the Pointage value based on the data selected and saved on the new tabs - Edit
    When User searches and open entity based on following filters
      | Client | NA | NA | NA |
    And Add <Screen> client details if not present
    And Click edit first <Screen> client row
    And Select '<DropDownValues>' in all drop downs and valid data in Période and Conseiller fields of <Screen> client page
    Then Verify that the Pointage field data also gets updated to '<PointageValue>' on <Screen> client page
    And Saves <Screen> client record
    Then All data diaplayes correctly in first row of <ClientTab> tab of client

    Examples: 
      | SNo | ClientTab            | Screen               | DropDownValues | PointageValue |
      |   1 | Ciblage d'entreprise | Ciblage d'entreprise | No             |             0 |
      |   2 | Ciblage d'entreprise | Ciblage d'entreprise |              0 |             0 |
      |   3 | Ciblage d'entreprise | Ciblage d'entreprise |              1 |             5 |
      |   4 | Ciblage d'entreprise | Ciblage d'entreprise |              2 |            10 |
      |   5 | QC Mesure            | Mesure de relation   | No             |             0 |
      |   6 | QC Mesure            | Mesure de relation   |              0 |             0 |
      |   7 | QC Mesure            | Mesure de relation   |              1 |             8 |
      |   8 | QC Mesure            | Mesure de relation   |              2 |            16 |
