Feature: Configure 3 Order Types & Tracks – Temp
  Description: The purpose of this feature is to test which fields that are displayed on Add Order page and which of them not, based on Order type.

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are displayed on Add Order page for order type – temp when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    Then Following fields should be available on Add Order Page while adding job/order of type '<JobType>'
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | VMS Requisition ID: | Reason Closed: | Reason Closed Comments: | Pay Rate: | Suggested Pay Rate: | Suggested Mark-up %: | Min Mark Up %: | Max Mark Up %: | Suggested Customer Bill Rate: | Min Bill Rate $: | Max Bill Rate $: | Category: | Required Skills: | Additional Skills: | Industry: | Certification Requirements: | Address: | Address 2: | City: | State or Province: | Zip | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are not displayed on Add Order page for order type – temp when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    Then Following fields should not be available on Add Order Page while adding job/order of type '<JobType>'
      | Skill ID | Job Duration | Primary Source | Reporting To Other | Open/Closed | Time Sheet Approver (Contact) | Suggested Salary | Min Salary | Max Salary | Perm Fee (%) | Flat Fee | Guarantee | Benefits | Bonus Package | Additional Information | Options Package | Education Requirements | Degree Requirements | Travel Requirements | Will Relocate? | Visa Sponsorship Provided |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are displayed on Edit Order page for order type – temp when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type '<JobType>' on the selected contact
    Then Following fields should be available on Edit Order Page
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | VMS Requisition ID: | Reason Closed: | Reason Closed Comments: | Pay Rate: | Suggested Pay Rate: | Suggested Mark-up %: | Min Mark Up %: | Max Mark Up %: | Suggested Customer Bill Rate: | Min Bill Rate $: | Max Bill Rate $: | Category: | Required Skills: | Additional Skills: | Industry: | Certification Requirements: | Address: | Address 2: | City: | State or Province: | Zip | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of fields mentioned below are not displayed on Edit Order page for order type – temp when order is added through Contact Overview page for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And Select 'Add Order' action in contact overview page
    And User creates an job/order of type '<JobType>' on the selected contact
    Then Following fields should not be available on Edit Order Page
      | Skill ID | Job Duration | Primary Source | Reporting To Other | Open/Closed | Time Sheet Approver (Contact) | Suggested Salary | Min Salary | Max Salary | Perm Fee (%) | Flat Fee | Guarantee | Benefits | Bonus Package | Additional Information | Options Package | Education Requirements | Degree Requirements | Travel Requirements | Will Relocate? | Visa Sponsorship Provided |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are displayed on Add Order page for order type – temp when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    Then Following fields should be available on Add Order Page while adding job/order of type '<JobType>' on selected contact
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | VMS Requisition ID: | Reason Closed: | Reason Closed Comments: | Pay Rate: | Suggested Pay Rate: | Suggested Mark-up %: | Min Mark Up %: | Max Mark Up %: | Suggested Customer Bill Rate: | Min Bill Rate $: | Max Bill Rate $: | Category: | Required Skills: | Additional Skills: | Industry: | Certification Requirements: | Address: | Address 2: | City: | State or Province: | Zip | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are not displayed on Add Order page for order type – temp when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    Then Following fields should not be available on Add Order Page while adding job/order of type '<JobType>' on selected contact
      | Skill ID | Job Duration | Primary Source | Reporting To Other | Open/Closed | Time Sheet Approver (Contact) | Suggested Salary | Min Salary | Max Salary | Perm Fee (%) | Flat Fee | Guarantee | Benefits | Bonus Package | Additional Information | Options Package | Education Requirements | Degree Requirements | Travel Requirements | Will Relocate? | Visa Sponsorship Provided |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are  displayed on Edit Order page for order type – temp when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And User creates an job/order of type '<JobType>' on the existing contact
    Then Following fields should be available on Edit Order Page
      | Order Owning Office | Owner: | Customer: | Contact: | Order Name: | Order Type: | Status: | Job Title: | Bill Code: | Work Location: | Start Date: | Scheduled End: | Reporting to Contact: | Total Positions: | Total Positions Change Reason: | Pending: | Pending Background: | # of Positions Remaining: | Shift: | Workdays: | Hours: | First Day Start Time: | Interview Required?: | Primary Source: | Order Info: | Published Description: | VMS Requisition ID: | Reason Closed: | Reason Closed Comments: | Pay Rate: | Suggested Pay Rate: | Suggested Mark-up %: | Min Mark Up %: | Max Mark Up %: | Suggested Customer Bill Rate: | Min Bill Rate $: | Max Bill Rate $: | Category: | Required Skills: | Additional Skills: | Industry: | Certification Requirements: | Address: | Address 2: | City: | State or Province: | Zip | Country: | Distributed to: | Distributed to LOB: | Individual(s): | Distribution List: |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |

  Scenario Outline: <SNo>. Verify that list of Fields mentioned below are  displayed on Edit Order page for order type – temp when order is added through Add->Order Option for Customer Type : '<CustomerType>'
    When A contact linked to the customer of type '<CustomerType>' exists in the Contact List View
    And User creates an job/order of type '<JobType>' on the existing contact
    Then Following fields should not be available on Edit Order Page
      | Skill ID | Job Duration | Primary Source | Reporting To Other | Open/Closed | Time Sheet Approver (Contact) | Suggested Salary | Min Salary | Max Salary | Perm Fee (%) | Flat Fee | Guarantee | Benefits | Bonus Package | Additional Information | Options Package | Education Requirements | Degree Requirements | Travel Requirements | Will Relocate? | Visa Sponsorship Provided |

    Examples: 
      | SNo | CustomerType  | JobType |
      |   1 | Corporate     | Temp    |
      |   2 | Transactional | Temp    |
