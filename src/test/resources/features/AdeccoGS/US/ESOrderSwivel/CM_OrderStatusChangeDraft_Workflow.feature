Feature: Eliminate Swivel – Order – Order Status Change Restrictions Workflows
  Description: The purpose of this feature is to test the Order status change restrictions.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: Verify ‘Accepting candidates’ order status update from Draft
    When User opens contact created in CM having customer with Work Locations from file placed in folder 'CM_OrderStatusChangeDraft_Workflow'
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type 'Temp' and status 'Draft' on the selected contact
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus          |
      | Accepting Candidates |
