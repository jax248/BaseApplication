Feature: Eliminate Swivel – Order – Order Status Change Restrictions Workflows
  Description: The purpose of this feature is to test the Order status change restrictions.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 16. Verify that even allowed status cannot be updated from ‘Accepting candidates’ when Pending Background is greater than 0 and # of Positions remaining is less than Total Positions
    When User opens contact created in CM having customer with Work Locations and Pending Background
    And Select 'Add Order' action in contact overview page
    Then User creates an job/order of type 'Temp' and status 'Accepting Candidates' on the selected contact
