Feature: Customization – Work Location pulls from Customer profile
  Description: The purpose of this feature is to test the customizations associated with work location field.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>.. Verify  user is able to add a new work location or edit the existing work location to customer from CM for Customer Type::<CustomerType>
    When User opens the 'Contacts' page
    And In contact list page, apply following filters
      | Customer Customer Type | <CustomerType> | CheckBox |
      | Status                 | Active         | CheckBox |
      | Customer Status        | Active         | CheckBox |
      | Owning Office          | 020319*        | Text     |
    And In contact list page, sort by following
      | CM Contact ID | Descending |
    And User opens first Customer from contact list view
    And Writes customer details to file '<FileName>'

    Examples: 
      | SNo | CustomerType  | FileName                              |
      | 1a  | Corporate     | WorkLocation_US_CorporateCust.txt     |
      | 1b  | Transactional | WorkLocation_US_TransactionalCust.txt |
