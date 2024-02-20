Feature: Employee Creation in BH
  Description: The purpose of this feature is to create Employee in BH that will be used in CM

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 1. Verify that various Employee information in BH is disabled in CM for same employee
    When User creates employee with all data required in CM employee Tab
    Then Employee is created successfully
