Feature: IBM Assess
  Description: This workflow is created to test IBM Assess on Employee to submit assessment through Email or through Take Test Button

  Scenario Outline: 1-<SNo>) Validate IBM Assess through Email procedure
    When A 'standard' user is logged into Bullhorn
    And User creates an '<Country>' employee for IBM Assess
    And Searches above created employee and starts assessment
    And Create and completes '<AssessmentType>' assessment using '<Method>'
    And A 'standard' user is logged into Bullhorn
    Then Verify assessment result

    Examples: 
      | SNo | Country | AssessmentType | Method      |
      |   1 | US      | single         | email link  |
      |   2 | US      | single         | test button |
      |   3 | US      | group          | test button |
      |   4 | CA      | single         | email link  |
      |   5 | CA      | single         | test button |
      |   6 | CA      | group          | test button |
