Feature: Enable Add Order Functionality
  Description: The purpose of this feature is to test the add order functionality in BH

  Background: User is logged in
    Given A 'admin' user is logged into Bullhorn and switches to 'Adecco GS QA'

  Scenario Outline: <SNo>. Verify that <JobType> type order is added through Add Order option when customer type is <CustomerType>
    When A contact linked to the customer of type '<CustomerType>' exists
    And User creates an job/order of type '<JobType>' and contact as created earlier
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobType  |
      |   1 | Corporate     | Perm     |
      |   2 | Corporate     | Temp     |
      |   3 | Corporate     | Pipeline |
      |   9 | Transactional | Perm     |
      |  10 | Transactional | Temp     |
      |  11 | Transactional | Pipeline |

  Scenario Outline: <SNo>. Verify that Add Order option is available when clicked on Select an Action in Contact Overview page when customer type is <CustomerType>
    When A contact linked to the customer of type '<CustomerType>' exists
    And User opens Contact created earlier
    And Select 'Add Order' action in contact overview page
    Then Add Job/Order page is opened

    Examples: 
      | SNo | CustomerType  |
      |   4 | Corporate     |
      |   8 | Transactional |

  Scenario Outline: <SNo>. Verify that <JobType> type order is added through Add Order option when customer type is <CustomerType>
    When A contact linked to the customer of type '<CustomerType>' exists
    And User opens Contact created earlier
    And Select 'Add Order' action in contact overview page
    And User fills all mandatory fields and select job/order type as '<JobType>'
    Then Job/Order should be saved successfully

    Examples: 
      | SNo | CustomerType  | JobType  |
      |   5 | Corporate     | Perm     |
      |   6 | Corporate     | Temp     |
      |   7 | Corporate     | Pipeline |
      |  12 | Transactional | Perm     |
      |  13 | Transactional | Temp     |
      |  14 | Transactional | Pipeline |
