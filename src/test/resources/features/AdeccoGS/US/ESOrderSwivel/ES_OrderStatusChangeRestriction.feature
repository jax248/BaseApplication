Feature: Eliminate Swivel – Validation of Screening tab Workflows
  Description: The purpose of this feature is to test the functioning of screening 
  tab in BH

  Background: User is logged In
    Given A 'admin' user is logged into Bullhorn and switches to 'Adecco GS QA'

  Scenario Outline: Verify order statuses that can be updated from Draft to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Draft' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus |
      | Declined    |
      | Canceled    |
      | On Hold     |

  Scenario Outline: Verify order statuses that can be updated from Accepting candidates to "<finalStatus>".
    When User opens an order of 'Temp' type and 'Accepting Candidates' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus |
      | Declined    |
      | Canceled    |
      | On Hold     |

  Scenario Outline: Verify order statuses that cannot be updated from Draft to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Draft' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Draft to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Placed      |
      | Completed   |

  Scenario Outline: Verify order statuses that cannot be updated from Accepting candidates to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Accepting Candidates' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Accepting Candidates to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Placed      |
      | Completed   |
      | Draft       |

  Scenario Outline: Verify order statuses that cannot be updated from Declined to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Declined' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Declined to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus          |
      | Completed            |
      | Draft                |
      | Canceled             |
      | On Hold              |
      | Accepting Candidates |

  Scenario Outline: Verify order statuses that cannot be updated from Placed to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Placed' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Placed to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus          |
      | Completed            |
      | Draft                |
      | Declined             |
      | Canceled             |
      | On Hold              |
      | Accepting Candidates |

  Scenario Outline: Verify order statuses that can be updated from Canceled to "<finalStatus>".
    When User opens an order of 'Temp' type and 'Canceled' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus          |
      | Accepting Candidates |

  Scenario Outline: Verify order statuses that can be updated from On Hold to "<finalStatus>".
    When User opens an order of 'Temp' type and 'On Hold' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus          |
      | Accepting Candidates |

  Scenario Outline: Verify order status Draft can be updated from Canceled only when CM ID is not present
    When User opens an order of 'Temp' type and 'Canceled' status not having CM ID
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus |
      | Draft       |

  Scenario Outline: Verify order status Draft cannot be updated from Canceled only when CM ID is present
    When User opens an order of 'Temp' type and 'Canceled' status having CM ID
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Canceled to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Draft       |

  Scenario Outline: Verify order statuses that cannot be updated from Canceled to "<finalStatus>"
    When User opens an order of 'Temp' type and 'Canceled' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from Canceled to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Completed   |
      | Placed      |
      | Declined    |
      | On Hold     |

  Scenario Outline: Verify order status Draft can be updated from On Hold only when CM ID is not present
    When User opens an order of 'Temp' type and 'On Hold' status not having CM ID
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Job/Order should be saved successfully

    Examples: 
      | finalStatus |
      | Draft       |

  Scenario Outline: Verify order status Draft cannot be updated from On Hold only when CM ID is present
    When User opens an order of 'Temp' type and 'On Hold' status having CM ID
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from On Hold to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Draft       |

  Scenario Outline: Verify order statuses that cannot be updated from On Hold to "<finalStatus>"
    When User opens an order of 'Temp' type and 'On Hold' status
    And Click on 'Edit' tab in job order overview page
    And User updates the order status to "<finalStatus>" on Edit Page and saves the Order
    Then Error message should appear as 'Changing Order Status from On Hold to <finalStatus> is not allowed' in Job Edit page

    Examples: 
      | finalStatus |
      | Completed   |
      | Placed      |
      | Declined    |
      | Canceled    |
