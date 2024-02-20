Feature: Default Owning Office for Orders
  
  Description: To check that in case of Transactional Customer, Order should not be created if Logged-in user does not have access to Customer Owning Office. For Corporate Customer, Order must get created in such case.

  Background: User is logged into BH
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: 1-<SNo> Verify Add Order functionality based on Customer owning office
    When User tries to create 'CA' Order of type '<Order_Type>' through '<Add_Order_Method>' option on '<Customer_Type>' Customer for which user '<Access_Permission>' have access
    Then User receives <Error_Yes_No> message on selecting contact of same customer
    And User validates the order owning office is <Order_Owning_office_State> in Add Job Final page

    Examples: 
      | SNo | Add_Order_Method | Order_Type  | Customer_Type | Access_Permission | Error_Yes_No | Order_Owning_office_State |
      |   1 | Fast Add         | Temp        | Transactional | Does not          | error        | NA                        |
      |   2 | Fast Add         | Temp        | Transactional | Does              | no error     | Read Only                 |
      |   3 | Contact Overview | Temp        | Transactional | Does not          | error        | NA                        |
      |   4 | Contact Overview | Temp        | Transactional | Does              | no error     | Read Only                 |
      |   5 | Fast Add         | Perm (POTD) | Transactional | Does not          | error        | NA                        |
      |   6 | Fast Add         | Perm (POTD) | Transactional | Does              | no error     | Read Only                 |
      |   7 | Contact Overview | Perm (POTD) | Transactional | Does not          | error        | NA                        |
      |   8 | Contact Overview | Perm (POTD) | Transactional | Does              | no error     | Read Only                 |
      |   9 | Fast Add         | Temp        | Corporate     | Does not          | no error     | NA                        |
      |  10 | Fast Add         | Temp        | Corporate     | Does              | no error     | Editable                  |
      |  11 | Contact Overview | Temp        | Corporate     | Does not          | no error     | NA                        |
      |  12 | Contact Overview | Temp        | Corporate     | Does              | no error     | Editable                  |
      |  13 | Fast Add         | Perm (POTD) | Corporate     | Does not          | no error     | NA                        |
      |  14 | Fast Add         | Perm (POTD) | Corporate     | Does              | no error     | Editable                  |
      |  15 | Contact Overview | Perm (POTD) | Corporate     | Does not          | no error     | NA                        |
      |  16 | Contact Overview | Perm (POTD) | Corporate     | Does              | no error     | Editable                  |

  Scenario: 2. Validate My Orders list view and check Distributed to office
    When User create a 'CA' Job Order and distribute it to 'Heather'
    Given A 'standard' user with name 'heather.malcolm' is logged into Bullhorn
    Then Verify Order is present
    And User validates the order owning office is Read Only in Job Edit page
