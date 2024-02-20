Feature: CASL requirements for Employee, Lead and Contact
  Description: The purpose of this feature is to validate CASL requirements for Employee, Contact and Lead in BH.

  Background: 
    Given A 'Standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) <Entity> CASL validation - BH Employee Create
    When User creates '<Entity>' having country as '<Country>'
    Then User validates the following column values in List view Page
      | Entity Name              | <Entity>                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS           | <Opted In - SMS>           |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity   | Country | Consent Type        | Opted Out - Mass Mailing | Opted In - SMS |
      |   1 | Employee | CA      | No Consent Obtained | Yes                      | No             |
      |   2 | Employee | US      | No Value Selected   | No                       | Yes            |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH Lead Create
    When User creates '<Entity>' having country as '<Country>'
    Then User validates the following column values in List view Page
      | Entity Name              | <Entity>                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS Messages  | <Opted In - SMS Messages>  |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS Messages |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity | Country | Consent Type        | Opted Out - Mass Mailing | Opted In - SMS Messages |
      |   3 | Lead   | CA      | No Consent Obtained | Yes                      | No                      |
      |   4 | Lead   | US      | No Value Selected   | No                       | Yes                     |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH Employee Update
    When User creates '<Entity>' having country as 'CA'
    And User updates Consent Type of '<Entity>' to '<Consent Type>'
    Then User validates the following column values in List view Page
      | Entity Name              | <Entity>                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS           | <Opted In - SMS>           |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity   | Consent Type              | Opted Out - Mass Mailing | Opted In - SMS |
      |   1 | Employee | Implied Consent           | No                       | Yes            |
      |   2 | Employee | Consent Received          | No                       | Yes            |
      |   3 | Employee | Unsubscribe-email         | Yes                      | Yes            |
      |   4 | Employee | Unsubscribe-SMS           | No                       | No             |
      |   5 | Employee | Unsubscribe-email and SMS | Yes                      | No             |
      |   6 | Employee | No Consent Obtained       | Yes                      | No             |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH Lead Update
    When User creates '<Entity>' having country as 'CA'
    And User updates Consent Type of '<Entity>' to '<Consent Type>'
    Then User validates the following column values in List view Page
      | Entity Name              | <Entity>                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS Messages  | <Opted In - SMS Messages>  |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS Messages |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity | Consent Type                        | Opted Out - Mass Mailing | Opted In - SMS Messages |
      |   7 | Lead   | No Consent Obtained                 | Yes                      | No                      |
      |   8 | Lead   | Unsubscribed Selected               | Yes                      | Yes                     |
      |   9 | Lead   | Solicited - Business Card           | No                       | Yes                     |
      |  10 | Lead   | Solicited - Express Consent Oral    | No                       | Yes                     |
      |  11 | Lead   | Solicited - Express Consent Written | No                       | Yes                     |
      |  12 | Lead   | Solicited - Implied Consent         | No                       | Yes                     |
      |  13 | Lead   | Solicited - Referral                | No                       | Yes                     |

  Scenario Outline: <SNo>) <Entity> CASL validation - BH Contact Update
    When User searches and open entity based on following filters
      | <Entity>     | NA              | NA       | NA        |
      | Country      | Canada          | Text     | NA        |
      | Consent Type | !<Consent Type> | CheckBox | Ascending |
    And User updates Consent Type of '<Entity>' to '<Consent Type>'
    Then User validates the following column values in List view Page
      | Entity Name              | <Entity>                   |
      | Consent Type             | <Consent Type>             |
      | Opted Out - Mass Mailing | <Opted Out - Mass Mailing> |
      | Opted In - SMS Messages  | <Opted In - SMS Messages>  |
    And Following column values are not editable on the List view Page
      | Consent Type | Opted Out - Mass Mailing | Opted In - SMS Messages |
    And A note gets created under Notes tab

    Examples: 
      | SNo | Entity  | Consent Type                        | Opted Out - Mass Mailing | Opted In - SMS Messages |
      |  14 | Contact | No Consent Obtained                 | Yes                      | No                      |
      |  15 | Contact | Unsubscribed Selected               | Yes                      | Yes                     |
      |  16 | Contact | Solicited - Business Card           | No                       | Yes                     |
      |  17 | Contact | Solicited - Express Consent Oral    | No                       | Yes                     |
      |  18 | Contact | Solicited - Express Consent Written | No                       | Yes                     |
      |  19 | Contact | Solicited - Implied Consent         | No                       | Yes                     |
      |  20 | Contact | Solicited - Referral                | No                       | Yes                     |
