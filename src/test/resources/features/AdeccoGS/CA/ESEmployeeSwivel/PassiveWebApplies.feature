Feature: Passive Web Applies
  Description: The purpose of this feature is to verify CASL field values for candidate synced to BH on Passive Apply

  Scenario: 2. Verify that candidate is created for the job apply using passive apply
    Given A 'standard' user with name 'heather.malcolm' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco CA' via source '_' and resume 'PassiveApply'
    Then Employee should be present in Employee list view page
    And Openes first employee from list view
    Then In employee overview page, Recruiter is diplayed as '026602 TD Financial Hub ON'
    And In employee overview page, Owning Office is diplayed as '026602 TD Financial Hub ON'
    And Click on 'Edit' tab
    Then In employee edit page, Recruiter is diplayed as '026602 TD Financial Hub ON'
    And In employee edit page, Owning Office is diplayed as '026602 TD Financial Hub ON'

  Scenario Outline: 3. Verify that Consent type value on candidate profile should be -Implied Consent(both on list view and edit pages)
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco CA' via source '_' and resume 'PassiveApply'
    Then In employee list page, following values are displayed
      | Consent Type | Implied Consent |
    And Openes first employee from list view
    And Click on 'Edit' tab
    Then Consent type value should be 'Implied Consent' in employee edit page

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |

  Scenario Outline: 4. Verify that Mass mail opt out field should be 'No' (on both list view and overview pages) for the candidate through passive apply
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco CA' via source '_' and resume 'PassiveApply'
    Then In employee list page, following values are displayed
      | Opted Out - Mass Mailing | No |
    And Openes first employee from list view
    Then Opted Out - Mass Mailing value should be 'No' in employee overview page

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |

  Scenario Outline: 5. Verify that Opted In - SMS value should be 'Yes' on list view page for the candidate through passive apply
    Given A 'standard' user of department '<user_type>' is logged into Bullhorn
    When User searches for the web applied employee from 'Adecco CA' via source '_' and resume 'PassiveApply'
    Then In employee list page, following values are displayed
      | Opted In - SMS | Yes |

    Examples: 
      | role  | user_type   |
      | Sales | amy.clemens |
