Feature: Easy Pay Validation Bundle 01
  Description: The purpose of this feature is to test the Easy Pay Validation_bundle 01 scenarios

  Background: User is logged In
    Given A 'standard' user is logged into Bullhorn

  Scenario: 2. DOB field validation on Easy Pay Tab
    When User creates an employee having owning office as '020319'
    And Click on 'Easy Pay' tab
    Then Verify that 'DOB' field should not appear on Easy Pay tab

  Scenario: 3. Validation of Paper check option and Paycard selection on Easy Pay tab
    When User open an employee whose address contains state as 'NY' having CM Emp Id
    And Click on 'Easy Pay' tab
    And Select Paper Check option for Payment Method and any Pay Card Refused option for Paper Check Reason
    And Click on Submit button in Easy Pay page
    Then Easy Pay details are saved successfully

  Scenario: 4. Paper check option appears disabled on Easy Pay tab
    When User open an employee whose address contains state as 'TX' having CM Emp Id
    And Click on 'Easy Pay' tab
    Then Verify 'Paper Check' option is disabled for Payment Method
