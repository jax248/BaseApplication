Feature: Configure 3 Order Types & Tracks – Perm
  Description: The purpose of this feature is to test which fields that are displayed on Add Order page and which of them not, based on Order type.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are displayed on Add Order page for order type – perm when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    Then Following fields should be available on Add Order Page while adding job/order of type '<JobType>'
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | Reason Closed: | Reason Closed Comments: | Suggested Salary: | Min Salary: | Max Salary: | Perm Fee (%): | Flat Fee | Guarantee: | Benefits: | Bonus Package: | Additional Information: | Options Package: | Category: | Required Skills: | Additional Skills: | Industry: | Education Requirements: | Degree Requirements: | Certification Requirements: | Will Relocate?: | Travel Requirements: | Visa Sponsorship Provided: | Address: | Address 2: | City: | State or Province: | Zip/Postal Code: | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are displayed on Edit Order page for order type – perm when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type '<JobType>' on the selected contact
    Then Following fields should be available on Edit Order Page
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | Reason Closed: | Reason Closed Comments: | Suggested Salary: | Min Salary: | Max Salary: | Perm Fee (%): | Flat Fee | Guarantee: | Benefits: | Bonus Package: | Additional Information: | Options Package: | Category: | Required Skills: | Additional Skills: | Industry: | Education Requirements: | Degree Requirements: | Certification Requirements: | Will Relocate?: | Travel Requirements: | Visa Sponsorship Provided: | Address: | Address 2: | City: | State or Province: | Zip/Postal Code: | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are not displayed on Add Order page for order type – perm when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    Then Following fields should not be available on Add Order Page while adding job/order of type '<JobType>'
      | Skill ID | Job Duration | Primary Source | VMS Requisition ID | Time Sheet Approver (Contact) | Pay Rate | Suggested Pay Rate | Suggested Mark-up % | Max Mark Up % | Min Mark Up % | Suggested Customer Bill Rate | Max Bill Rate $ | Min Bill Rate $ |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are not displayed on Edit Order page for order type – perm when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type '<JobType>' on the selected contact
    Then Following fields should not be available on Edit Order Page
      | Skill ID | Job Duration | Primary Source | VMS Requisition ID | Time Sheet Approver (Contact) | Pay Rate | Suggested Pay Rate | Suggested Mark-up % | Max Mark Up % | Min Mark Up % | Suggested Customer Bill Rate | Max Bill Rate $ | Min Bill Rate $ |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are displayed on Add Order page for order type – perm when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    Then Following fields should be available on Add Order Page while adding job/order of type '<JobType>' on selected contact
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | Reason Closed: | Reason Closed Comments: | Suggested Salary: | Min Salary: | Max Salary: | Perm Fee (%): | Flat Fee | Guarantee: | Benefits: | Bonus Package: | Additional Information: | Options Package: | Category: | Required Skills: | Additional Skills: | Industry: | Education Requirements: | Degree Requirements: | Certification Requirements: | Will Relocate?: | Travel Requirements: | Visa Sponsorship Provided: | Address: | Address 2: | City: | State or Province: | Zip/Postal Code: | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are not displayed on Add Order page for order type – perm when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    Then Following fields should not be available on Add Order Page while adding job/order of type '<JobType>' on selected contact
      | Skill ID | Job Duration | Primary Source | VMS Requisition ID | Time Sheet Approver (Contact) | Pay Rate | Suggested Pay Rate | Suggested Mark-up % | Max Mark Up % | Min Mark Up % | Suggested Customer Bill Rate | Max Bill Rate $ | Min Bill Rate $ |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are  displayed on Edit Order page for order type – perm when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And User creates an job/order of type '<JobType>' on the existing contact
    Then Following fields should be available on Edit Order Page
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | Reason Closed: | Reason Closed Comments: | Suggested Salary: | Min Salary: | Max Salary: | Perm Fee (%): | Flat Fee | Guarantee: | Benefits: | Bonus Package: | Additional Information: | Options Package: | Category: | Required Skills: | Additional Skills: | Industry: | Education Requirements: | Degree Requirements: | Certification Requirements: | Will Relocate?: | Travel Requirements: | Visa Sponsorship Provided: | Address: | Address 2: | City: | State or Province: | Zip/Postal Code: | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are  displayed on Edit Order page for order type – perm when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And User creates an job/order of type '<JobType>' on the existing contact
    Then Following fields should not be available on Edit Order Page
      | Skill ID | Job Duration | Primary Source | VMS Requisition ID | Time Sheet Approver (Contact) | Pay Rate | Suggested Pay Rate | Suggested Mark-up % | Max Mark Up % | Min Mark Up % | Suggested Customer Bill Rate | Max Bill Rate $ | Min Bill Rate $ |

    Examples: 
      | SNo | CustomerType  | JobType           |
      |   1 | Corporate     | Perm off the desk |
      |   2 | Transactional | Perm off the desk |
