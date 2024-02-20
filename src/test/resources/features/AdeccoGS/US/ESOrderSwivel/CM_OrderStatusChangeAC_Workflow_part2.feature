Feature: Eliminate Swivel – Order – Order Status Change Restrictions Workflows
  Description: The purpose of this feature is to test the Order status change restrictions.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: Verify that even allowed status cannot be updated from ‘Accepting candidates’ when Pending Background is greater than 0 and # of Positions remaining is less than Total Positions
    When User opens job updated in CM and integrated to BH from file placed in folder 'CM_OrderStatusChangeAC_Workflow'
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Accepting Candidates to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Declined    |
      | Canceled    |
      | On Hold     |
