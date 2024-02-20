Feature: ORD024 - Flex Field Integration for CA
  Description: The purpose of this feature is to test flex field integration.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>. Verify new Order created in BH of status as draft will not have CM ID generated for order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type            | Transactional | CheckBox |
      | Status                        | Active        | CheckBox |
      | Client Status                 | Active        | CheckBox |
      | Client Customer Owning Office | 026501*       | Text     |
      | Client Contract Required      | No            | CheckBox |
      | Role                          | Orderer       | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields except work location, select status as 'Draft' and select canada job/order type as '<JobOrderType>'
    Then CM Job ID is not present

    Examples: 
      | SNo | JobOrderType |
      | 1a  | Perm (POTD)  |
      | 1b  | Temp         |
      | 1c  | Pipeline     |

  @NA
  Scenario Outline: <SNo>. Verify new Order created in BH of status <OrderStatus> will have CM ID generated for order of type <JobOrderType>.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type            | Transactional | CheckBox |
      | Status                        | Active        | CheckBox |
      | Client Status                 | Active        | CheckBox |
      | Client Customer Owning Office | 026501*       | Text     |
      | Client Contract Required      | No            | CheckBox |
      | Role                          | Orderer       | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields except work location, select status as '<OrderStatus>' and select canada job/order type as '<JobOrderType>'
    Then CM Job ID is not present

    Examples: 
      | SNo | JobOrderType | OrderStatus          |
      | 2a  | Perm (POTD)  | Accepting Candidates |
      | 2b  | Perm (POTD)  | Placed               |
      | 2c  | Perm (POTD)  | Declined             |
      | 2d  | Perm (POTD)  | On Hold              |
      | 2e  | Perm (POTD)  | Canceled             |
      | 2f  | Temp         | Accepting Candidates |
      | 2g  | Temp         | Placed               |
      | 2h  | Temp         | Declined             |
      | 2i  | Temp         | On Hold              |
      | 2j  | Temp         | Canceled             |
      | 2k  | Pipeline     | Accepting Candidates |
      | 2l  | Pipeline     | Placed               |
      | 2m  | Pipeline     | Declined             |
      | 2n  | Pipeline     | On Hold              |
      | 2o  | Pipeline     | Canceled             |

  Scenario Outline: <SNo>. Verify that mentioned Flex fields and Contact fields should not be available on Order Edit page for order of type <JobOrderType>.
    When User opens the 'Orders' page
    And In job/order list page, apply following filters
      | Order Type | <JobOrderType> | CheckBox |
      | Status     | Draft          | CheckBox |
    And In job/order list page, sort by following
      | CM Job ID | Descending |
    And User opens first Job/Order from Job/Order list view
    And Click on 'Edit' tab in job order overview page
    Then Following fields should not be available on Edit Order Page
      | Bill To | Web Time Approver | Sales Exec |

    Examples: 
      | SNo | JobOrderType |
      | 6a  | Perm (POTD)  |
      | 6b  | Temp         |
      | 6c  | Pipeline     |

  Scenario Outline: <SNo>. Verify that mentioned Flex fields and Contact fields should be available on Invoice Reporting page for order of type <JobOrderType>.
    When User opens the 'Orders' page
    And In job/order list page, apply following filters
      | Order Type | <JobOrderType> | CheckBox |
      | Status     | Draft          | CheckBox |
    And In job/order list page, sort by following
      | CM Job ID | Descending |
    And User opens first Job/Order from Job/Order list view
    And Click on 'Invoicing and Reporting' tab in job order overview page
    Then Following fields should be available on Order Invoicing And Reporting Page
      | Bill To | Web Time Approver | Sales Exec |

    Examples: 
      | SNo | JobOrderType |
      | 7a  | Perm (POTD)  |
      | 7b  | Temp         |
