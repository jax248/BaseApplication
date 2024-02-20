Feature: ORD011 - Total Positions calculations for US & CA
  Description: The purpose of this feature is to test Total Positions Calculations.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 3. Verify Total Positions updated in BH is reflected in CM Order
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type | Transactional | CheckBox |
      | Status                 | Active        | CheckBox |
      | Customer Status        | Active        | CheckBox |
      | Owning Office          | 020319*       | Text     |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Contact from contact list view
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type 'Temp' and status 'Accepting Candidates' on the selected contact
