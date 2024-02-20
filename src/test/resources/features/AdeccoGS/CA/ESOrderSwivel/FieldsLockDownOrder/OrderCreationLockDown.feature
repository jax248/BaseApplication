Feature: Fields lockdown in Order - Create
  
  Description: To validate Lockdown of fields on Order while creating a new order or editing it or based on their Status

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <Sno>)Validate User is not allowed to update '<Contact_Field>' field of order of type '<BH_Order_Type>' is created in BH through '<Add_Order_Option>' option on '<Customer_Type>' customer, having '<Contact_Type>' contact, created in CM
    When User tries to create 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' through '<Add_Order_Option>' option on '<Customer_Type>' Customer created in CM
    Then User should not be able to update '<Contact_Field>' to other contact of same customer while adding order
    And User should not be allowed to update 'Customer' while adding order

    Examples: 
      | Sno | Add_Order_Option | Customer_Type   | Contact_Field     | BH_Order_Status      | Contact_Type | BH_Order_Type |
      |   1 | Fast Add         | Contractual     | Requestor Contact | Draft                | Orderer      | Temp          |
      |   2 | Fast Add         | Contractual     | Reporting To      | Draft                | Report To    | Temp          |
      |   3 | Fast Add         | Contractual     | Requestor Contact | Draft                | Orderer      | Perm (POTD)   |
      |   4 | Fast Add         | Contractual     | Reporting To      | Draft                | Report To    | Perm (POTD)   |
      |   5 | Fast Add         | Contractual     | Requestor Contact | Draft                | Orderer      | Pipeline      |
      |   6 | Fast Add         | Contractual     | Reporting To      | Draft                | Report To    | Pipeline      |
      |   7 | Contact Overview | Contractual     | Requestor Contact | Draft                | Orderer      | Temp          |
      |   8 | Contact Overview | Contractual     | Reporting To      | Draft                | Report To    | Temp          |
      |   9 | Contact Overview | Contractual     | Requestor Contact | Draft                | Orderer      | Perm (POTD)   |
      |  10 | Contact Overview | Contractual     | Reporting To      | Draft                | Report To    | Perm (POTD)   |
      |  11 | Contact Overview | Contractual     | Requestor Contact | Draft                | Orderer      | Pipeline      |
      |  12 | Contact Overview | Contractual     | Reporting To      | Draft                | Report To    | Pipeline      |
      |  13 | Fast Add         | Non Contractual | Requestor Contact | Draft                | Orderer      | Temp          |
      |  14 | Fast Add         | Non Contractual | Reporting To      | Draft                | Report To    | Temp          |
      |  15 | Fast Add         | Non Contractual | Requestor Contact | Draft                | Orderer      | Perm (POTD)   |
      |  16 | Fast Add         | Non Contractual | Reporting To      | Draft                | Report To    | Perm (POTD)   |
      |  17 | Fast Add         | Non Contractual | Requestor Contact | Draft                | Orderer      | Pipeline      |
      |  18 | Fast Add         | Non Contractual | Reporting To      | Draft                | Report To    | Pipeline      |
      |  19 | Contact Overview | Non Contractual | Requestor Contact | Draft                | Orderer      | Temp          |
      |  20 | Contact Overview | Non Contractual | Reporting To      | Draft                | Report To    | Temp          |
      |  21 | Contact Overview | Non Contractual | Requestor Contact | Draft                | Orderer      | Perm (POTD)   |
      |  22 | Contact Overview | Non Contractual | Reporting To      | Draft                | Report To    | Perm (POTD)   |
      |  23 | Contact Overview | Non Contractual | Requestor Contact | Draft                | Orderer      | Pipeline      |
      |  24 | Contact Overview | Non Contractual | Reporting To      | Draft                | Report To    | Pipeline      |
      |  25 | Fast Add         | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  26 | Fast Add         | Contractual     | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  27 | Fast Add         | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  28 | Fast Add         | Contractual     | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
      |  29 | Contact Overview | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  30 | Contact Overview | Contractual     | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  31 | Contact Overview | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  32 | Contact Overview | Contractual     | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
      |  33 | Fast Add         | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  34 | Fast Add         | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  35 | Fast Add         | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  36 | Fast Add         | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
      |  37 | Contact Overview | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  38 | Contact Overview | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  39 | Contact Overview | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  40 | Contact Overview | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
