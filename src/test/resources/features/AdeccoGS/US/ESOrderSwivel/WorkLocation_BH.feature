Feature: Customization – Work Location pulls from Customer profile - US
  Description: The purpose of this feature is to test the customizations associated with work location field.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>. Verify Worklocation list on add order page when order of type <JobOrderType> is added through Contact Overview page option is pulled the list of Work Locations associated with the same selected Customer of type <CustomerType> to which Contact is linked
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    Then Work Location field will have all worklocations fetched earlier for Order Type as '<JobOrderType>'

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 1a  | Corporate     | Perm (POTD)  | Yes                    |
      | 1b  | Corporate     | Temp         | Yes                    |
      | 1c  | Corporate     | Pipeline     | Yes                    |
      | 1d  | Transactional | Perm (POTD)  | No                     |
      | 1e  | Transactional | Temp         | No                     |
      | 1f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify order is saved after filling all mandatory details when order of type <JobOrderType> is added through Contact Overview page option with the Customer of type <CustomerType> to which Contact is linked
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    Then Work Location field will have all worklocations fetched earlier for Order Type as '<JobOrderType>'
    And User fills all mandatory fields in Add Job Final page and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 2a  | Corporate     | Perm (POTD)  | Yes                    |
      | 2b  | Corporate     | Temp         | Yes                    |
      | 2c  | Corporate     | Pipeline     | Yes                    |
      | 2d  | Transactional | Perm (POTD)  | No                     |
      | 2e  | Transactional | Temp         | No                     |
      | 2f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify Worklocation list on add order page when order of type <JobOrderType> is added through Add->Order option is pulled the list of Work Locations associated with the same selected Customer of type <CustomerType> to which Contact is linked
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And User Click on add 'Job/Order' button
    Then Work Location field will have all worklocations fetched earlier for Order Type as '<JobOrderType>'

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 3a  | Corporate     | Perm (POTD)  | Yes                    |
      | 3b  | Corporate     | Temp         | Yes                    |
      | 3c  | Corporate     | Pipeline     | Yes                    |
      | 3d  | Transactional | Perm (POTD)  | No                     |
      | 3e  | Transactional | Temp         | No                     |
      | 3f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify Worklocation list on add order page when order of type <JobOrderType> is added through Add->Order option is pulled the list of Work Locations associated with the same selected Customer of type <CustomerType> to which Contact is linked
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And User Click on add 'Job/Order' button
    Then Work Location field will have all worklocations fetched earlier for Order Type as '<JobOrderType>'
    And User fills all mandatory fields in Add Job Final page and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 4a  | Corporate     | Perm (POTD)  | Yes                    |
      | 4b  | Corporate     | Temp         | Yes                    |
      | 4c  | Corporate     | Pipeline     | Yes                    |
      | 4d  | Transactional | Perm (POTD)  | No                     |
      | 4e  | Transactional | Temp         | No                     |
      | 4f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify Worklocation dropdown list values on edit order page of any existing order of type <JobOrderType> is pulled the list of Work Locations associated with the same selected Customer of type <CustomerType> to which Contact is linked
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And User creates an job/order of type '<JobOrderType>' and contact as created earlier
    And Click on 'Edit' tab in job order overview page
    Then Work Location field will have all worklocations fetched earlier in Edit page

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 5a  | Corporate     | Perm (POTD)  | Yes                    |
      | 5b  | Corporate     | Temp         | Yes                    |
      | 5c  | Corporate     | Pipeline     | Yes                    |
      | 5d  | Transactional | Perm (POTD)  | No                     |
      | 5e  | Transactional | Temp         | No                     |
      | 5f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify  user is not able to remove Customer on Order edit page for order type <JobOrderType>
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully
    And Click on 'Edit' tab in job order overview page
    Then Customer field is non editable

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 6a  | Corporate     | Perm (POTD)  | Yes                    |
      | 6b  | Corporate     | Temp         | Yes                    |
      | 6c  | Corporate     | Pipeline     | Yes                    |
      | 6d  | Transactional | Perm (POTD)  | No                     |
      | 6e  | Transactional | Temp         | No                     |
      | 6f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify  user is able to select a new Work location listed for the Customer of type <CustomerType> in the order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully
    And Click on 'Edit' tab in job order overview page
    Then User is able to select different Work Location field

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 8a  | Corporate     | Perm (POTD)  | Yes                    |
      | 8b  | Corporate     | Temp         | Yes                    |
      | 8c  | Corporate     | Pipeline     | Yes                    |
      | 8d  | Transactional | Perm (POTD)  | No                     |
      | 8e  | Transactional | Temp         | No                     |
      | 8f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify  order is saved with new selected work location for the Customer of type <CustomerType> in the order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully
    And Click on 'Edit' tab in job order overview page
    Then User is able to select different Work Location field
    And Click save button
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 9a  | Corporate     | Perm (POTD)  | Yes                    |
      | 9b  | Corporate     | Temp         | Yes                    |
      | 9c  | Corporate     | Pipeline     | Yes                    |
      | 9d  | Transactional | Perm (POTD)  | No                     |
      | 9e  | Transactional | Temp         | No                     |
      | 9f  | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify  work locations details on the order are not editable from BH for the Customer of type <CustomerType> in the order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Click on 'Work Locations' tab in Client/Company/Customer Overview page
    And Store all worklocations for this customer
    And User closes current tab
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully
    And Click on 'Edit' tab in job order overview page
    Then Work Location fields are non editable

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 10a | Corporate     | Perm (POTD)  | Yes                    |
      | 10b | Corporate     | Temp         | Yes                    |
      | 10c | Corporate     | Pipeline     | Yes                    |
      | 10d | Transactional | Perm (POTD)  | No                     |
      | 10e | Transactional | Temp         | No                     |
      | 10f | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>. Verify  that for Draft Status - Work Location will be an optional field for the Customer of type <CustomerType> in the order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields except work location, select status as 'Draft' and select job/order type as '<JobOrderType>'
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 14a | Corporate     | Perm (POTD)  | Yes                    |
      | 14b | Corporate     | Temp         | Yes                    |
      | 14c | Corporate     | Pipeline     | Yes                    |
      | 14d | Transactional | Perm (POTD)  | No                     |
      | 14e | Transactional | Temp         | No                     |
      | 14f | Transactional | Pipeline     | No                     |

  Scenario Outline: <SNo>.Verify  that for Accepting Candidates Status - Work Location is a required field for the Customer of type <CustomerType> in the order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type          | <CustomerType>           | CheckBox |
      | Status                          | Active                   | CheckBox |
      | Customer Status                 | Active                   | CheckBox |
      | Customer Customer Owning Office | 020319*                  | Text     |
      | Customer Contract Required      | <ClientContractRequired> | CheckBox |
      | Type                            | Orderer                  | CheckBox |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields except work location, select status as 'Accepting Candidates' and select job/order type as '<JobOrderType>'
    Then Error message should appear as 'Work Location is required.' in Job Edit page

    Examples: 
      | SNo | CustomerType  | JobOrderType | ClientContractRequired |
      | 15a | Corporate     | Perm (POTD)  | Yes                    |
      | 15b | Corporate     | Temp         | Yes                    |
      | 15c | Corporate     | Pipeline     | Yes                    |
      | 15d | Transactional | Perm (POTD)  | No                     |
      | 15e | Transactional | Temp         | No                     |
      | 15f | Transactional | Pipeline     | No                     |
