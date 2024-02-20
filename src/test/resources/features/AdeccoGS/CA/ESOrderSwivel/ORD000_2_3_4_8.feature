Feature: Customization – Work Location pulls from Customer profile - CA
  Description: The purpose of this feature is to test the customizations associated with work location field.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Verify that perm type order is added through Add Order option when customer type is Contractual and status as Accepting Candidates
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type            | Corporate | CheckBox |
      | Status                        | Active    | CheckBox |
      | Client Status                 | Active    | CheckBox |
      | Client Customer Owning Office | 026501*   | Text     |
      | Client Contract Required      | Yes       | CheckBox |
      | Role                          | Orderer   | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    Then Following fields should be available on Add Order Page while adding job/order of type 'Perm (POTD)'
      | Recruiter Owner: | Client: | Requestor Contact: | Order Name: | Order Type: | Status: | Job Title: | Work Location: | Reporting to Contact: | Total Positions: | Job Description: | Open/Closed: |
    And User fills all mandatory fields in Add Job Final Canada page and select job/order type as 'Perm (POTD)' and status as 'Accepting Candidates'
    Then Job/Order should be saved successfully

  Scenario: 2. Verify that temp type order is added through Add Order option when customer type is Non-Contractual and status as Draft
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
    Then Following fields should be available on Add Order Page while adding job/order of type 'Temp'
      | Order Owning Office | Recruiter Owner: | Client: | Requestor Contact: | Order Name: | Order Type: | Status: | Start Date: | Estimated End: | Total Positions: | Job Description: | Open/Closed: |
    And User fills all mandatory fields in Add Job Final Canada page and select job/order type as 'Temp' and status as 'Draft'
    Then Job/Order should be saved successfully

  Scenario: 3. Verify that temp type order is added through Add Order option when customer type is Contractual and status as Draft
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type            | Corporate | CheckBox |
      | Status                        | Active    | CheckBox |
      | Client Status                 | Active    | CheckBox |
      | Client Customer Owning Office | 026501*   | Text     |
      | Client Contract Required      | Yes       | CheckBox |
      | Role                          | Orderer   | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    Then Following fields should be available on Add Order Page while adding job/order of type 'Temp'
      | Order Owning Office | Recruiter Owner: | Client: | Requestor Contact: | Order Name: | Order Type: | Status: | Work Location: | Start Date: | Estimated End: | Total Positions: | Job Description: |
    And User fills all mandatory fields in Add Job Final Canada page and select job/order type as 'Temp' and status as 'Draft'
    Then Job/Order should be saved successfully

  Scenario: 4. Verify that perm type order is added through Add Order option when customer type is Contractual and status as Draft
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Client Type            | Corporate | CheckBox |
      | Status                        | Active    | CheckBox |
      | Client Status                 | Active    | CheckBox |
      | Client Customer Owning Office | 026501*   | Text     |
      | Client Contract Required      | Yes       | CheckBox |
      | Role                          | Orderer   | CheckBox |
    And In contact list page, sort by following
      | External ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    Then Following fields should be available on Add Order Page while adding job/order of type 'Perm (POTD)'
      | Recruiter Owner: | Client: | Requestor Contact: | Order Name: | Order Type: | Status: | Work Location: | Start Date: | Total Positions: | Job Description: | Open/Closed: |
    And User fills all mandatory fields in Add Job Final Canada page and select job/order type as 'Perm (POTD)' and status as 'Draft'
    Then Job/Order should be saved successfully

  Scenario: 5. Verify that perm type order is added through Add Order option when customer type is Non-Contractual and status as Draft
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
    Then Following fields should be available on Add Order Page while adding job/order of type 'Perm (POTD)'
      | Order Owning Office | Recruiter Owner: | Client: | Requestor Contact: | Order Name: | Order Type: | Status: | Start Date: | Total Positions: | Job Description: | Open/Closed: |
    And User fills all mandatory fields in Add Job Final Canada page and select job/order type as 'Perm (POTD)' and status as 'Draft'
    Then Job/Order should be saved successfully
