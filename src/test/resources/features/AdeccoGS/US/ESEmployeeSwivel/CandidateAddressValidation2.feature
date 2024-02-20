Feature: Candidate Address Validation - New
  Description: The purpose of this feature is to test the Candidate address validation on BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>. Verify Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill invalid values in mailing address and save
    Then Alert message should contain 'The Mailing Address you entered is either not valid'

    Examples: 
      | SNo | EmployeeStatus |
      |   1 | In Process     |
      |   4 | Available      |

  Scenario: 2. Verify Employee gets saved with address filled in when clicked on OK in Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to In Process from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', fill invalid values in mailing address and save
    Then Alert message should contain 'If you are sure the address is correct'
    And Accept alert
    Then Employee record gets saved successfully

  Scenario Outline: <SNo>. Verify Pop Up Message for invalid Primary and valid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill invalid values in primary address and save
    Then Alert message should contain 'Primary Address you entered is either not valid'

    Examples: 
      | SNo | EmployeeStatus |
      |   3 | In Process     |
      |   5 | Available      |

  Scenario Outline: <SNo>. Verify Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill invalid values in mailing address and save
    And Accept alert
    And Click on 'Edit' tab
    Then Error message should appear 'Mailing Address has not been validated. Please enter a valid Address and click save.'
    And Mailing address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   6 | In Process     |
      |   8 | Available      |

  Scenario Outline: <SNo>. Verify Pop Up Message for invalid Primary and valid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill invalid values in primary address and save
    And Accept alert
    And Click on 'Edit' tab
    Then Error message should appear 'Primary Address has not been validated. Please enter a valid Address and click save.'
    And Primary address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |   7 | In Process     |
      |   9 | Available      |

  Scenario Outline: <SNo>. Verify Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill no value in mailing address 2 and save
    Then Alert message should contain 'Mailing Address you entered is either not valid'

    Examples: 
      | SNo | EmployeeStatus |
      |  10 | In Process     |
      |  13 | Available      |

  Scenario: 11. Verify Employee gets saved with address filled in when clicked on OK in Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to In Process from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', fill no value in mailing address 2 and save
    Then Alert message should contain 'are sure the address is correct click'
    And Accept alert
    Then Employee record gets saved successfully

  Scenario Outline: <SNo>. Verify Pop Up Message for invalid Primary and valid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill no value in primary address 2 and save
    Then Alert message should contain 'Primary Address you entered is either not valid'

    Examples: 
      | SNo | EmployeeStatus |
      |  12 | In Process     |
      |  14 | Available      |

  Scenario Outline: <SNo>. Verify Pop Up Message for valid Primary and invalid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill no value in mailing address 2 and save
    And Accept alert
    And Click on 'Edit' tab
    Then Error message should appear 'Mailing Address has not been validated. Please enter a valid Address and click save.'
    And Mailing address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |  15 | In Process     |
      |  17 | Available      |

  Scenario Outline: <SNo>. Verify Pop Up Message for invalid Primary and valid Mailing Address where employee status is changed to <EmployeeStatus> from New Lead
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to '<EmployeeStatus>', fill no value in primary address 2 and save
    And Accept alert
    And Click on 'Edit' tab
    Then Error message should appear 'Primary Address has not been validated. Please enter a valid Address and click save.'
    And Primary address fields highlighted in red

    Examples: 
      | SNo | EmployeeStatus |
      |  16 | In Process     |
      |  18 | Available      |

  Scenario: 19. Verify Continue button functionality after saving the record with incorrectly updated zip code
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', clear all address fields except primary address 2, enter invalid zip in primary address and save
    And Accept alert
    Then Employee record gets saved successfully

  Scenario: 20. Verify OK button functionality after saving the record with incorrectly updated zip code
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', clear all address fields except primary address 2, enter invalid zip in primary address and save
    And Decline alert
    And Enter values in all address fields and save
    Then Employee record gets saved successfully

  Scenario: 21. Verify validation message on updating incorrect zip code on above employee of scenario 11
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process', clear all address fields except primary address 2, enter invalid zip in primary address and save
    Then Alert message should contain 'The Primary and Mailing Address you entered is either not valid'

  Scenario: 23. Verify no Validation Message is received for correctly updated
    When User creates an employee
    And Click on 'Edit' tab
    And Update status to 'In Process' and save
    Then Employee record gets saved successfully
