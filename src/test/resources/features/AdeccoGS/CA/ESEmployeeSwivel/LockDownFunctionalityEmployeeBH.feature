Feature: Lock Down Functionality within CM
  Description: The purpose of this feature is to test the functionality which is disabled in CM

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  @NA
  Scenario: 12. Verify error message on entering invalid mailing address on employee in BH
    When User creates a canadian employee
    And Click on 'Edit' tab
    And Enters invalid mailing address and saves the record
    Then Error message should appear as 'Primary Email format is not valid.' in Employee Edit Page

  @NA
  Scenario: 13. Verify employee record get saved on entering valid mailing address on employee in BH
    When User creates a canadian employee
    And Click on 'Edit' tab
    And Enters invalid mailing address and saves the record
    Then Error message should appear as 'Primary Email format is not valid.' in Employee Edit Page
    And Enters valid mailing address and saves the record
    Then Employee record gets saved successfully

  Scenario: 16. Verify the fields that will no longer be needed on employee in BH
    When User Click on add 'Employee' button
    Then Following fields should not be available on Add Employee Page
      | Prev Legal Name | Feeder | Assignment Length | Distance | Max Travel Time | Notice Needed | Geographic Preferences |

  Scenario: 10. Verify the fields that will be  non visible in BH
    When User open Employee list view
    Then Following fields should not be available on Employee List Page
      | Hours | Days | Student |
    And User selects first employee from the Employee List Page
    Then Following fields should not be available on Employee Overview Page
      | Hours | Days | Student |
    And Click on 'Edit' tab
    Then Following fields should not be available on Employee Edit Page
      | Hours | Days | Student |

  Scenario: 14. Verify the fields that will no longer be needed on employee in BH
    When User open Employee list view
    Then Following fields should not be available on Employee List Page
      | Prev Legal Name | Feeder | Assignment Length | Distance | Max Travel Time | Notice Needed | Geographic Preferences |
    And User selects first employee from the Employee List Page
    Then Following fields should not be available on Employee Overview Page
      | Prev Legal Name | Feeder | Assignment Length | Distance | Max Travel Time | Notice Needed | Geographic Preferences |
    And Click on 'Edit' tab
    Then Following fields should not be available on Employee Edit Page
      | Prev Legal Name | Feeder | Assignment Length | Distance | Max Travel Time | Notice Needed | Geographic Preferences |

  Scenario: 21. Verify the fields that will be visible  in BH
    When User open Employee list view
    Then Following fields should be available on Employee List Page
      | Emergency Contact Name | Emergency Contact Phone |
    And User selects first employee from the Employee List Page
    And Click on 'Edit' tab
    Then Following fields should be available on Employee Edit Page
      | Emergency Contact Name: | Emergency Contact Phone: |
    And User Click on add 'Employee' button
    Then Following fields should be available on Add Employee Page
      | Emergency Contact Name: | Emergency Contact Phone: |
