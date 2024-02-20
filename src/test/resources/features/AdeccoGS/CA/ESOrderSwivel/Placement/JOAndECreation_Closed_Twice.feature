Feature: BH CM Plaement E2E Workflow - 2
  Description: Creating an Assignment in CM and then validating assignment is synced to BH

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Validate an assignment is created in CM and synced to BH for 'CA' Order Type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' for '<Customer_Type>' Customer '<Background>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>' Twice and validate fields related to total positions count
    When 'CA' Order of type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer '<Background>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>' for position counts '<Positions_count_logic>'
    And User creates an 'CA' employee twice

    Examples: 
      | SNo | Add_Order_Option | Customer_Type   | CM_Assignment_Status | BH_Assignment_Status | BH_Emp_Status | Background         | Positions_count_logic |
      |   1 | Fast Add         | Non Contractual | Closed               | Closed               | Placed        | Without background | zero                  |
      |   2 | Contact Overview | Non Contractual | Closed               | Closed               | Placed        | Without background | zero                  |
      |   3 | Fast Add         | Contractual     | Closed               | Closed               | Placed        | Without background | zero                  |
      |   4 | Contact Overview | Contractual     | Closed               | Closed               | Placed        | Without background | zero                  |
