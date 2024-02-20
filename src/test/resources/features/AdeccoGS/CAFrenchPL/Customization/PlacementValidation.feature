Feature: Placement Validations
  Description: The purpose of this feature is to validate Placement requirements and customizations for Orders in BH under French PL.

  Scenario Outline: 1-<SNo>) Lockdown of Commission Info Tab
    When A '<UserType>' user is logged into Bullhorn
    And User searches and open entity based on following filters
      | Placement | NA       | NA       | NA |
      | Statut    | Approuvé | CheckBox | NA |
    Then User should <EditableOrNot> to click on Add Commission info button under Commissions Info tab

    Examples: 
      | SNo | UserType | EditableOrNot |
      |   1 | Standard | not be able   |

  Scenario Outline: 1-<SNo>) Lockdown of Commission Info Tab
    When A '<UserType>' user is logged into Bullhorn and switches to 'Adecco GS French Canada QA'
    And User searches and open entity based on following filters
      | Placement | NA       | NA       | NA |
      | Statut    | Approuvé | CheckBox | NA |
    Then User should <EditableOrNot> to click on Add Commission info button under Commissions Info tab

    Examples: 
      | SNo | UserType | EditableOrNot |
      |   2 | Admin    | be able       |

  Scenario Outline: 2-<SNo>) Placement Edit Validation
    When A '<UserType>' user is logged into Bullhorn
    And User searches and open entity based on following filters
      | Job           | NA         | NA       | NA |
      | Type d'emploi | Temporaire | CheckBox | NA |
    And User creates Placement on above created job/order and employee
    Then Placement Overview page should not display an advisory message
    And The Placement Edit page should <Display> an advisory message

    Examples: 
      | SNo | UserType | Display       |
      |   1 | Standard | not displayed |

  Scenario Outline: 2-<SNo>) Placement Edit Validation
    When A '<UserType>' user is logged into Bullhorn and switches to 'Adecco GS French Canada QA'
    And User searches and open entity based on following filters
      | Job           | NA         | NA       | NA |
      | Type d'emploi | Temporaire | CheckBox | NA |
    And User creates Placement on above created job/order and employee
    Then Placement Overview page should not display an advisory message
    And The Placement Edit page should <Display> an advisory message

    Examples: 
      | SNo | UserType | Display   |
      |   2 | Admin    | displayed |

  Scenario Outline: 2-<SNo>) Placement Edit Validation
    When A 'Admin' user is logged into Bullhorn and switches to '<Interface>'
    And User searches and open entity based on following filters
      | Job          | NA            | NA       | NA |
      | <ColumnName> | <ColumnValue> | CheckBox | NA |
    And User creates Placement on above created job/order and employee
    Then Placement Overview page should not display an advisory message
    And The Placement Edit page should <Display> an advisory message

    Examples: 
      | SNo | Interface                  | Display   | ColumnName    | ColumnValue |
      |   3 | Adecco GS Canada QA        | displayed | Order Type    | Temp        |
      |   4 | Adecco GS French Canada QA | displayed | Type d'emploi | Temporaire  |

  Scenario Outline: 3-<SNo>) Placement Edit Validation
    When A 'Standard' user is logged into Bullhorn
    And User create 'CA FPL' job/order of type 'Temporaire' having start date as '01/01/2020' and end date as 'NA'
    And User creates 'CA FPL' Employee of type 'Temporaire', valid SIN/SSN that starts with 9, work permit expiration date set as '<PermitDate>' and Work permit file set as '<FileData>'
    And User creates Placement on above created job/order and employee
    And Updates the Placement by changing the Start date to '<StartDate>'
    Then Placement should <SaveNotSaved> saved and error message should be displayed as '<ErrorMessage>'

    Examples: 
      | SNo | FileData  | PermitDate | StartDate  | SaveNotSaved | ErrorMessage                                                                                          |
      |   1 | No / Non  | 02/01/2020 | 01/01/2020 | not be       | Work Permit must be on file and Work Permit Valid Until must be greater than the Placement Start Date |
      |   2 | No / Non  | NA         | 01/01/2020 | not be       | Work Permit must be on file and Work Permit Valid Until must be greater than the Placement Start Date |
      |   3 | Yes / Oui | 02/01/2020 | 03/01/2020 | not be       | Work Permit must be on file and Work Permit Valid Until must be greater than the Placement Start Date |
      |   4 | NA        | 02/01/2020 | 01/01/2020 | not be       | Work Permit must be on file and Work Permit Valid Until must be greater than the Placement Start Date |
      |   5 | Yes / Oui | NA         | 01/01/2020 | not be       | Work Permit must be on file and Work Permit Valid Until must be greater than the Placement Start Date |
      |   6 | Yes / Oui | 02/01/2020 | 01/01/2020 | be           | NA                                                                                                    |

  Scenario Outline: 4-<SNo>) Placement Edit Validation
    When A 'Standard' user is logged into Bullhorn
    And User create 'CA FPL' job/order having customer type as '<CustomerType>'
    And User creates an 'CA FPL' employee without CM/additional details
    And User creates Placement on above created job/order and employee
    And Updates the Placement by changing the Status to '<NewPlacementStatus>'
    Then Placement should <SaveNotSaved> saved and error message should be displayed as '<ErrorMessage>'

    Examples: 
      | SNo | CustomerType        | NewPlacementStatus | SaveNotSaved | ErrorMessage                                                                  |
      |   1 | Contrat National    | Soumis             | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   2 | Contrat National    | Rejeté             | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   3 | Contrat National    | Envoi à navision   | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   4 | Contrat National    | Approuvé           | be           | NA                                                                            |
      |   5 | Contrat Provisional | Soumis             | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   6 | Contrat Provisional | Rejeté             | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   7 | Contrat Provisional | Envoi à navision   | not be       | Email Notification or Distribution List is required when updating a Placement |
      |   8 | Contrat Provisional | Approuvé           | be           | NA                                                                            |
      |   9 | Contrat Local       | Soumis             | be           | NA                                                                            |
      |  10 | Contrat Local       | Rejeté             | be           | NA                                                                            |
      |  11 | Contrat Local       | Envoi à navision   | be           | NA                                                                            |

  Scenario: 5-1) Validation of Redeployment Indicator in Placement
    When A 'Standard' user is logged into Bullhorn
    And User create 'CA FPL' job/order of type 'Temporaire' having start date as '01/01/2020' and end date as 'current date - 10'
    And User creates an 'CA FPL' employee without CM/additional details
    And User creates Placement on above created job/order and employee
    And User create 'CA FPL' job/order of type 'Temporaire' having start date as 'current date - 3' and end date as 'NA'
    And User creates Placement on above created job/order and employee
    Then User validates the following column values in List view Page
      | Placement     | NA  |
      | Redéploiement | Yes |

  Scenario: 5-234) Validation of Redeployment Indicator in Placement
    When A 'Standard' user is logged into Bullhorn
    And User create 'CA FPL' job/order of type 'Temporaire' having start date as '01/01/2020' and end date as 'current date - 10'
    And User creates an 'CA FPL' employee without CM/additional details
    And User creates Placement on above created job/order and employee
    And User create 'CA FPL' job/order of type 'Temporaire' having start date as 'current date - 6' and end date as 'NA'
    And User creates Placement on above created job/order and employee
    Then User validates the following column values in List view Page
      | Placement     | NA |
      | Redéploiement | No |
    And Updates the Placement by changing the Start date to 'current date - 5'
    Then User validates the following column values in List view Page
      | Placement     | NA  |
      | Redéploiement | Yes |
    And Updates the Placement by changing the Start date to 'current date'
    Then User validates the following column values in List view Page
      | Placement     | NA |
      | Redéploiement | No |

  Scenario: 6) Validation of Placement Owner
    When A 'Standard' user with name 'genevieve.ferlatte' is logged into Bullhorn
    And User create 'CA FPL' job/order so that it not Synch to CM
    And User creates an 'CA FPL' employee without CM/additional details
    And User creates Placement on above created job/order and employee
    Then User validates the following column values in List view Page
      | Placement            | NA                 |
      | Shortlist Ajouté par | Genevieve Ferlatte |
    And Following column values are not editable on the List view Page
      | Shortlist Ajouté par |
    And User validates 'Shortlist Ajouté par' field is not disaplyed on the Placement Edit Page

  Scenario Outline: 7-<SNo>) Validation of Candidat Status update based on Placement Status
    When A 'Standard' user is logged into Bullhorn
    And User searches and open entity based on following filters
      | Placement     | NA     | NA       | NA |
      | Type d'emploi | <Type> | CheckBox | NA |
    And Updates the Placement by changing the Status to '<Plc_Status>'
    Then Verify that candidate status should get updated to 'Placed Or Placé' and Date Disponible field should be set to '<Date_Available>' in relevent pages.

    Examples: 
      | SNo | Type       | Plc_Status       | Date_Available                                      |
      |   1 | Permanent  | Approuvé         | NA                                                  |
      |   2 | Permanent  | Envoi à Navision | NA                                                  |
      |   5 | Temporaire | Approuvé         | 1 day after the estimated End Date of the placement |
      |   6 | Temporaire | Envoi à Navision | 1 day after the estimated End Date of the placement |

  Scenario Outline: 7-<SNo>) Validation of Candidat Status update based on Placement Status
    When A 'Standard' user is logged into Bullhorn
    And User searches and open entity based on following filters
      | Placement            | NA          | NA       | NA        |
      | Shortlist Ajouté par | Amy Clemens | TextBox  | NA        |
      | Type d'emploi        | NA          | CheckBox | Ascending |
    And Updates the Placement by changing the Status to '<Plc_Status>'
    Then Verify that candidate status should get updated to 'Placed Or Placé' and Date Disponible field should be set to '<Date_Available>' in relevent pages.

    Examples: 
      | SNo | Type        | Plc_Status       | Date_Available |
      |   3 | Direct Hire | Approuvé         | NA             |
      |   4 | Direct Hire | Envoi à Navision | NA             |
