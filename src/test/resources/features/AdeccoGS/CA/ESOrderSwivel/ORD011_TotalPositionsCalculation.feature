Feature: ORD011 - Total Positions calculations for CA
  Description: The purpose of this feature is to test Total Positions Calculations.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1 Verify Total Positions field is present on Order Overview page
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
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    Then Following fields should be present in Overview tab for the Job
      | Total Position |

  Scenario: 2 Validate User is able to update Total Positions field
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
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    Then Total Positions field should be editable

  Scenario: 4 Verify Pending, Remaining and Pending Background fields appear as Read Only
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
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    Then Pending Field should be read only
    And Pending Background Field should be read only
    And # of Positions Remaining Field should be read only

  Scenario: 7 - Validate Total Positions Change Reason is a required field when Total position is updated in BH.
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
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    And User updates the Total Positions to '100'
    And Enters no value in Total Position Change Reason and saves the Order
    Then Error message should appear as 'Please enter a reason for the change.' in Job Edit page

  Scenario: 8 - Validate after updating Total Positions and Total Positions Change Reason then order should be saved successfully.
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type    | Transactional | CheckBox |
      | Status                | Active        | CheckBox |
      | Client Status         | Active        | CheckBox |
      | Contact Owning Office | 026501*       | Text     |
      | Role                  | Orderer       | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    And User updates the Total Positions to '100'
    And Updates Total Position Change Reason to 'TestReason' and saves the Order
    Then Job/Order should be saved successfully

  Scenario: 9 - Validate Pending and Remaining counts should be updated correctly after 15 mins as scheduled job will run at every 15 mins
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
    And User creates a canada job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    And User updates the Total Positions to '100'
    And Updates Total Position Change Reason to 'TestReason' and saves the Order
    Then Job/Order should be saved successfully
    And No of Postions Remaining field in Job Overview Page should be updated to '100'
