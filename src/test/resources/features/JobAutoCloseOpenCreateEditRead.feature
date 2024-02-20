Feature: Pharmacy – Job Orders get updated to Closed for Soliant Pharmacy and RPh Dept if no activity is performed on Orders in last one day {Auto Close Job is configured for {daysToClose} = 1 day}

  Scenario: 1. User reads an excel
    When User reads an excel

  Scenario: 2. User creates an excel
    When User creates an excel

  Scenario Outline: Edit Job orders for '<department>' and '<status>'
    When A 'standard' user of department '<department>' is logged into Bullhorn
    Then User edits job with Status "<status>" for Department "<department>" successfully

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

  Scenario: 3. User writes an excel
    When User writes an excel
