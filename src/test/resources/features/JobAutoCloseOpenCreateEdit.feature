Feature: Pharmacy – Job Orders get updated to Closed for Soliant Pharmacy and RPh Dept if no activity is performed on Orders in last one day {Auto Close Job is configured for {daysToClose} = 1 day}

  Scenario: 1. User creates an excel for creating candidates and editing
    When User creates an excel for creating candidates and editing

  Scenario Outline: Create Job orders for department '<department>' and status '<status>'
    When A 'standard' user of department '<department>' is logged into Bullhorn
    Then User creates job with Status "<status>" for Department "<department>" edit

    Examples: 
      | department       | status               |
      | Soliant Pharmacy | Accepting Candidates |
      | Soliant Pharmacy | Draft Status         |
      | Soliant Pharmacy | Cancelled            |
      | Soliant Pharmacy | Declined             |
      | Soliant Pharmacy | Lost                 |
      | Soliant Pharmacy | Pending              |
      | Soliant Pharmacy | Recruiting           |
      | Soliant Pharmacy | Covered              |
      | Soliant Pharmacy | Filled               |
      | RPH Pharmacy     | Accepting Candidates |
      | RPH Pharmacy     | Draft Status         |
      | RPH Pharmacy     | Cancelled            |
      | RPH Pharmacy     | Declined             |
      | RPH Pharmacy     | Lost                 |
      | RPH Pharmacy     | Pending              |
      | RPH Pharmacy     | Recruiting           |
      | RPH Pharmacy     | Covered              |
      | RPH Pharmacy     | Filled               |

  Scenario: 2. User writes an excel for creating candidates and editing
    When User writes an excel for creating candidates and editing
