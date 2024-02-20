Feature: BH CM Plaement E2E Workflow - 3
  Description: Creating an Assignment in CM and then validating assignment is synced to BH

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>) Validate an assignment is created in CM and synced to BH for 'CA' Order Type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' for '<Customer_Type>' Customer '<Background>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>' Passive Apply
    And User updates '<Web_Apply_Type>' employee from Site 'AdeccoCA' and add easy pay and address details created on 'CA' Order of type 'Temp', status 'Accepting Candidates' is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer '<Background>' created in CM for CM Assignment Status '<CM_Assignment_Status>', BH Assignment Status '<BH_Assignment_Status>' and BH Emp Status as '<BH_Emp_Status>' for position counts 'NA'
    Then Add details in Candidate/Employee so that it Sync to CM

    Examples: 
      | SNo | Add_Order_Option | Customer_Type   | CM_Assignment_Status | BH_Assignment_Status | BH_Emp_Status        | Background         | Web_Apply_Type |
      |   1 | Fast Add         | Non Contractual | Pending              | NA                   | Placed Pending Start | Without background | Passive Apply  |
      |   2 | Contact Overview | Non Contractual | Pending              | NA                   | Placed Pending Start | Without background | Passive Apply  |
      |   3 | Fast Add         | Contractual     | Pending              | NA                   | Placed Pending Start | Without background | Passive Apply  |
      |   4 | Contact Overview | Contractual     | Pending              | NA                   | Placed Pending Start | Without background | Passive Apply  |
