Feature: Eliminate Swivel – Validation of Additional information/Payroll tab Workflows
  Description: The purpose of this feature is to test the screening tab in BH

  Background: User is logged in
    Given A 'standard' user is logged into Bullhorn

  Scenario: 12. Verify the fields not present in Overview tab for the employee
    When User creates a canadian employee
    Then Following fields should not be present in Overview tab for the employee
      | Work and remain in this country | Refused bond | Unemployment | Eighteen and Older | If reporting is required, then look at the DOB. | Convicted of crimes | Consider Asmts Which Require Drug and/or Alcohol Testing | Total UI wage and State to compare | Non- Resident Alien | Occupational tax paid |

  Scenario: 13. Verify the fields not present in Edit tab for the employee
    When User creates a canadian employee
    And Click on 'Edit' tab
    Then Following fields should not be present in Edit tab for the employee
      | Work and remain in this country | Refused bond | Unemployment | Eighteen and Older | If reporting is required, then look at the DOB. | Convicted of crimes | Consider Asmts Which Require Drug and/or Alcohol Testing | Total UI wage and State to compare | Non- Resident Alien | Occupational tax paid | ACA |

  Scenario: 15. Verify the fields not present in BH on employee listview page
    When User creates a canadian employee
    And Searches created employee in Listview
    Then Following fields should not be present in filter in the employee list view page
      | Work and remain in this country | Refused bond | Unemployment | Eighteen and Older | If reporting is required, then look at the DOB. | Convicted of crimes | Consider Asmts Which Require Drug and/or Alcohol Testing | Total UI wage and State to compare | Non- Resident Alien | Occupational tax paid | ACA |

  Scenario: 18. Verify Federal Exempt effective year option appear on tax info tab
    When User creates a canadian employee
    And Click on 'Tax Info' tab
    Then Federal Exempt effective year will be present on the tax info tab for an employee
