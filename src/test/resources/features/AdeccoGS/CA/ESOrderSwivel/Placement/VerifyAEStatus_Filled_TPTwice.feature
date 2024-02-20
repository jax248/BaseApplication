Feature: BH CM Plaement E2E Workflow - 4
  Description: Creating an Assignment in CM and then validating assignment/placement and employee status in BH

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Validate Assignment/Placement and Employee Status BH for Order Type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' for '<Customer_Type>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>' '<Employee_Type>' and validate fields related to total positions count
    Then Assignment/Placement status in BH is updated to '<BH_Assignment_Status>' for 'CA' employee type '<Employee_Type>' and order of type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer '<Background>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>'
    And Candidate/Employee status in BH is updated to '<BH_Emp_Status>'
    And Fields related to total position count should be updated correctly in BH order and status to 'NA'
    And User must enter Total Positions Change Reason if Total Positions is allowed to change
    And User should not be allowed to lower the Total Positions below the number of assignments created in BH order

    Examples: 
      | SNo | Employee_Type | Add_Order_Option | Customer_Type   | CM_Assignment_Status | BH_Assignment_Status | BH_Emp_Status | Background         | Positions_count_logic | BH_Order_Status_Updated |
      |   1 | Twice         | Fast Add         | Non Contractual | Filled               | Approved             | Placed        | Without background | less than total       | Accepting Candidates    |
      |   2 | Twice         | Contact Overview | Non Contractual | Filled               | Approved             | Placed        | Without background | less than total       | Accepting Candidates    |
      |   3 | Twice         | Fast Add         | Contractual     | Filled               | Approved             | Placed        | Without background | less than total       | Accepting Candidates    |
      |   4 | Twice         | Contact Overview | Contractual     | Filled               | Approved             | Placed        | Without background | less than total       | Accepting Candidates    |
      |   5 | Twice         | Fast Add         | Non Contractual | Filled               | Approved             | Placed        | Without background | zero                  | Placed                  |
      |   6 | Twice         | Contact Overview | Non Contractual | Filled               | Approved             | Placed        | Without background | zero                  | Placed                  |
      |   7 | Twice         | Fast Add         | Contractual     | Filled               | Approved             | Placed        | Without background | zero                  | Placed                  |
      |   8 | Twice         | Contact Overview | Contractual     | Filled               | Approved             | Placed        | Without background | zero                  | Placed                  |
