Feature: Fields lockdown in Order - Edit
  
  Description: To validate Lockdown of fields on Order while creating a new order or editing it or based on their Status

  Background: Customer is created in CM and synced to BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <Sno>)Validate User is not allowed to update '<Contact_Field>' field of order of type '<BH_Order_Type>' is edited in BH created on  '<Customer_Type>' customer, having '<Contact_Type>' contact, created in CM
    When User tries to edit 'CA' Order of type '<BH_Order_Type>' and status '<BH_Order_Status>' created on '<Customer_Type>' Customer created in CM
    Then User should not be able to update '<Contact_Field>' to other contact of same customer while editing order
    And User should not be allowed to update 'Customer,Order Owning Office' while editing order

    Examples: 
      | Sno | Customer_Type   | Contact_Field     | BH_Order_Status      | Contact_Type | BH_Order_Type |
      |   1 | Contractual     | Requestor Contact | Draft                | Orderer      | Temp          |
      |   2 | Contractual     | Reporting To      | Draft                | Report To    | Temp          |
      |   3 | Contractual     | Requestor Contact | Draft                | Orderer      | Perm (POTD)   |
      |   4 | Contractual     | Reporting To      | Draft                | Report To    | Perm (POTD)   |
      |   5 | Contractual     | Requestor Contact | Draft                | Orderer      | Pipeline      |
      |   6 | Contractual     | Reporting To      | Draft                | Report To    | Pipeline      |
      |   7 | Non Contractual | Requestor Contact | Draft                | Orderer      | Temp          |
      |   8 | Non Contractual | Reporting To      | Draft                | Report To    | Temp          |
      |   9 | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  10 | Contractual     | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  11 | Contractual     | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  12 | Contractual     | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
      |  13 | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Temp          |
      |  14 | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Temp          |
      |  15 | Non Contractual | Requestor Contact | Accepting Candidates | Orderer      | Perm (POTD)   |
      |  16 | Non Contractual | Reporting To      | Accepting Candidates | Report To    | Perm (POTD)   |
