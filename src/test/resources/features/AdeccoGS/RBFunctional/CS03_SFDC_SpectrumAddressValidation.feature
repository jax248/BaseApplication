Feature: CS03: SFDC - Spectrum Address Validation
  Description: This feature contains validation and standardizing address data for Customers, Contacts and Work Locations

  Scenario Outline: 1-<SNo>) Create and Update Work Location
    Given A user of role 'Test' is logged into Salesforce
    When User <Action> a Work Location with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in Work location page in Salesforce
    And Valid Address field should be <CheckedUnChecked> in Salesforce

    Examples: 
      | SNo | Action  | Address | DisplayedOrNot | Toast_message                                | CheckedUnChecked |
      |   1 | Create  | Valid   | displayed      | was created                                  | Checked          |
      |   2 | Create  | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |
      |   3 | Updated | Valid   | displayed      | was saved                                    | Checked          |
      |   4 | Updated | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |

  #Integration code needs to be uypdated once Integration starts working
  @NA
  Scenario Outline: 2-<SNo>) Address Validation for Customer update in Salesforce
    Given A user of role 'Test' is logged into Salesforce
    When User Update a FO Customer with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in FO Customer page in Salesforce
    And A 'Standard' user is logged into Bullhorn
    And Validate the FO Customer address is <Sync> in Bullhorn

    Examples: 
      | SNo | Address | DisplayedOrNot | Toast_message                                | Sync        |
      |   1 | Valid   | displayed      | was saved.                                   | synched     |
      |   2 | Invalid | displayed      | Address is invalid.Kindly update the address | not synched |

  #Integration code needs to be uypdated once Integration starts working
  @NA
  Scenario Outline: 3-<SNo>) Address Validation for FO Contact update with <Address> address in Salesforce
    Given A user of role 'Test' is logged into Salesforce
    When User Update a FO Contact with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in FO Contact page in Salesforce
    And A 'Standard' user is logged into Bullhorn
    And Validate the FO Contact address is <Sync> in Bullhorn

    Examples: 
      | SNo | Address | DisplayedOrNot | Toast_message                                | Sync        |
      |   1 | Valid   | displayed      | was saved.                                   | synched     |
      |   2 | Invalid | displayed      | Address is invalid.Kindly update the address | not synched |

  #Integration code needs to be uypdated once Integration starts working
  @NA
  Scenario Outline: 3-<SNo>) Address Validation for FO Contact update with <Address> address in Salesforce
    Given A 'Standard' user is logged into Bullhorn
    When User Update a Contact with <Address> Address with saving in Bullhorn
    Then Verify that alert message is <DisplayedOrNot> as <AlertMessage> in Contact Edit page in Bullhorn
    And User logs out from Bullhorn
    Given A user of role 'Test' is logged into Salesforce
    And Validate the FO Contact address is <Sync> in Salesforce

    Examples: 
      | SNo | Address | DisplayedOrNot | AlertMessage | Sync        |
      |   3 | Valid   | not displayed  | NA           | synched     |
      |   4 | Invalid | displayed      | not saved    | not synched |

  #Integration code needs to be uypdated once Integration starts working
  @NA
  Scenario Outline: 4-<SNo>) Address Validation for Work Location created with <Address> address in Salesforce
    Given A user of role 'Test' is logged into Salesforce
    When User create a Work Location with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in Work Location page in Salesforce
    And A 'Standard' user is logged into Bullhorn
    And Validate the Work Location address is <Sync> in Bullhorn

    Examples: 
      | SNo | Address | DisplayedOrNot | Toast_message                                | Sync        |
      |   1 | Valid   | displayed      | was saved.                                   | synched     |
      |   2 | Invalid | displayed      | Address is invalid.Kindly update the address | not synched |

  #WL Create/Edit code needs to be updated
  #Integration code needs to be uypdated once Integration starts working
  @NA
  Scenario Outline: 4-<SNo>) Address Validation for Work Location created with <Address> address in Bullhorn
    Given A 'Standard' user is logged into Bullhorn
    When User create a Work Location with <Address> Address with saving in Bullhorn
    Then Verify that alert message is <DisplayedOrNot> as <AlertMessage> in Work Location page in Bullhorn
    And User logs out from Bullhorn
    Given A user of role 'Test' is logged into Salesforce
    And Validate the Work Location address is <Sync> in Salesforce

    Examples: 
      | SNo | Address | DisplayedOrNot | AlertMessage | Sync        |
      |   3 | Valid   | not displayed  | NA           | synched     |
      |   4 | Invalid | displayed      | not saved    | not synched |

  Scenario Outline: 5-<SNo>) Create and Update Bill To
    Given A user of role 'Test' is logged into Salesforce
    When User <Action> a Bill To with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in Bill To page in Salesforce
    And Valid Address field should be <CheckedUnChecked> in Salesforce

    Examples: 
      | SNo | Action  | Address | DisplayedOrNot | Toast_message                                | CheckedUnChecked |
      |   1 | Create  | Valid   | displayed      | was created                                  | Checked          |
      |   2 | Create  | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |
      |   3 | Updated | Valid   | displayed      | was saved                                    | Checked          |
      |   4 | Updated | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |

  Scenario Outline: 6-<SNo>) Create and Update FO Customer
    Given A user of role 'Test' is logged into Salesforce
    When User <Action> a FO Customer with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in FO Customer page in Salesforce
    And Valid Address field should be <CheckedUnChecked> in Salesforce

    Examples: 
      | SNo | Action  | Address | DisplayedOrNot | Toast_message                                | CheckedUnChecked |
      |   1 | Create  | Valid   | displayed      | was created                                  | Checked          |
      |   2 | Create  | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |
      |   3 | Updated | Valid   | displayed      | was saved                                    | Checked          |
      |   4 | Updated | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |

  Scenario Outline: 7-<SNo>) Create and Update FO Contact
    Given A user of role 'Test' is logged into Salesforce
    When User <Action> a FO Contact with <Address> Address without saving in Salesforce
    Then Verify that toast message is <DisplayedOrNot> as <Toast_message> in FO Contact page in Salesforce
    And Valid Address field should be <CheckedUnChecked> in Salesforce

    Examples: 
      | SNo | Action  | Address | DisplayedOrNot | Toast_message                                | CheckedUnChecked |
      |   1 | Create  | Valid   | displayed      | was created                                  | Checked          |
      |   2 | Create  | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |
      |   3 | Updated | Valid   | displayed      | was saved                                    | Checked          |
      |   4 | Updated | Invalid | displayed      | Address is invalid.Kindly update the address | Unchecked        |
